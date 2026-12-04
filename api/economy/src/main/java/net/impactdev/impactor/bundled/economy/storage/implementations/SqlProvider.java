package net.impactdev.impactor.bundled.economy.storage.implementations;

import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.currency.CurrencyManager;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionResult;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import net.impactdev.impactor.api.storage.connections.sql.SqlConnection;
import net.impactdev.impactor.bundled.economy.accounts.AccountSnapshot;
import net.impactdev.impactor.bundled.economy.accounts.ImpactorAccount;
import net.impactdev.impactor.bundled.economy.storage.EconomyStorageImplementation;
import net.impactdev.impactor.bundled.economy.transactions.TransactionBuilder;
import net.impactdev.impactor.bundled.economy.transactions.TransactionRequest;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Stream;

public record SqlProvider(SqlConnection factory) implements EconomyStorageImplementation {

    @Override
    public String name() {
        return this.factory.name();
    }

    @Override
    public void init() throws Exception {
        this.factory.init();
    }

    @Override
    public void shutdown() throws Exception {
        this.factory.shutdown();
    }

    @Override
    public Account account(UUID uuid) throws Exception {
        String query = "SELECT currency, balance FROM accounts WHERE uuid = ?";
        try (Connection connection = this.factory.connection()) {
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setBytes(1, this.uuidToBytes(uuid));

                try (ResultSet results = statement.executeQuery()) {
                    Map<Currency, BigDecimal> balances = new HashMap<>();
                    while (results.next()) {
                        Optional<Currency> currency = this.currency(results.getString("currency"));
                        if (currency.isPresent()) {
                            balances.put(currency.get(), results.getBigDecimal("balance"));
                        }
                    }

                    // Don't try to save, transact will take care of this as requests are made
                    return ImpactorAccount.create(this, uuid, balances);
                }
            }
        }
    }

    @Override
    public EconomyTransaction transact(TransactionRequest request) throws Exception {
        // TODO - Before committing, we need to log the transaction. Also how to do so when a rollback is issued

        if (request.type() == TransactionType.TRANSFER && (request.source() == null || request.source().owner().equals(request.target().owner()))) {
            return this.transaction(request, TransactionResult.INVALID);
        }

        if (request.amount().signum() <= 0) {
            return this.transaction(request, TransactionResult.INVALID);
        }

        try (Connection connection = this.factory.connection()) {
            connection.setAutoCommit(false);

            try {
                if (request.type() == TransactionType.TRANSFER) {
                    Account source = request.source();
                    Account target = request.target();

                    // The following ensures we obtain locks always in the same order. This avoids a potential
                    // A -> B and B -> A deadlock when two requests of opposing nature are made at the same time.
                    List<Account> ordered = Stream.of(source, target)
                            .sorted(Comparator.comparing(Account::owner))
                            .toList();

                    // Acquire locks for both accounts. We must do this first to ensure another transaction
                    // cannot possibly conflict with the working request
                    List<LockedAccount> locked = new ArrayList<>(ordered.size());
                    for (Account account : ordered) {
                        BigDecimal balance = this.lock(connection, account, request.currency());
                        TransactionType type = request.source().owner().equals(account.owner())
                                ? TransactionType.WITHDRAW
                                : TransactionType.DEPOSIT;

                        locked.add(new LockedAccount(account, type, balance));
                    }

                    // Now actually update the accounts
                    for (LockedAccount lock : locked) {
                        TransactionRequest individualized = new TransactionRequest(
                                request.currency(),
                                null,
                                lock.account,
                                request.amount(),
                                lock.type,
                                request.timestamp()
                        );

                        TransactionResult result = this.transact$update(connection, lock.balance, individualized);
                        if (result != TransactionResult.SUCCESS) {
                            connection.rollback();
                            return this.transaction(request, result);
                        }
                    }

                    connection.commit();
                    return this.transaction(request, TransactionResult.SUCCESS);
                } else {
                    BigDecimal balance = this.lock(connection, request.target(), request.currency());
                    TransactionResult result = this.transact$update(connection, balance, request);

                    connection.commit();
                    return this.transaction(request, result);
                }
            } catch (SQLException ex) {
                try {
                    connection.rollback();
                    return this.transaction(request, TransactionResult.FAILED);
                } catch (SQLException rollback) {
                    rollback.addSuppressed(ex);
                    throw rollback;
                }
            }
        }
    }

    private TransactionResult transact$update(Connection connection, BigDecimal balance, TransactionRequest request) throws SQLException {
        Account account = request.target();
        Currency currency = request.currency();
        TransactionType type = request.type();

        BigDecimal amount = switch (type) {
            case DEPOSIT -> balance.add(request.amount());
            case WITHDRAW -> balance.subtract(request.amount());
            case SET -> request.amount();
            case RESET -> currency.properties().starting();
            default -> throw new IllegalStateException("Unexpected value: " + type);
        };

        this.update(connection, account, currency, amount);
        return TransactionResult.SUCCESS;
    }

    @Override
    public void delete(UUID uuid) throws Exception {
        String sql = "DELETE FROM accounts WHERE uuid = ?";
        try (Connection connection = this.factory.connection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBytes(1, this.uuidToBytes(uuid));

            if (statement.executeUpdate() != 1) {
                throw new SQLException("Failed to delete account: " + uuid);
            }
        }
    }

    @Override
    public Set<AccountSnapshot> best(Currency currency, int limit) throws Exception {
        String query = "SELECT uuid, balance FROM accounts WHERE currency = ? ORDER BY balance DESC LIMIT ?";

        try (Connection connection = this.factory.connection(); PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, currency.key().toString());
            statement.setInt(2, limit);

            Set<AccountSnapshot> accounts = new LinkedHashSet<>();
            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    accounts.add(new AccountSnapshot(
                            this.bytesToUUID(results.getBytes("uuid")),
                            currency,
                            results.getBigDecimal("balance")
                    ));
                }
            }

            return accounts;
        }
    }

    @Override
    public Set<EconomyTransaction> transactions(UUID account, @Nullable Currency currency, int limit) throws Exception {
        return Set.of();
    }

    private BigDecimal lock(Connection connection, Account account, Currency currency) throws SQLException {
        String insert = "INSERT INTO accounts (uuid, currency, balance) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE balance = balance";
        String query = "SELECT balance FROM accounts WHERE uuid = ? AND currency = ? FOR UPDATE";

        try (PreparedStatement statement = connection.prepareStatement(insert)) {
            statement.setBytes(1, this.uuidToBytes(account.owner()));
            statement.setString(2, currency.key().toString());
            statement.setBigDecimal(3, currency.properties().starting());

            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setBytes(1, this.uuidToBytes(account.owner()));
            statement.setString(2, currency.key().toString());

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Target account balance not found: " + account);
                }

                return result.getBigDecimal("balance");
            }
        }
    }

    private void update(Connection connection, Account account, Currency currency, BigDecimal balance) throws SQLException {
        String query = "UPDATE accounts SET balance = ? WHERE uuid = ? AND currency = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setBigDecimal(1, balance);
            statement.setString(2, account.owner().toString());
            statement.setString(3, currency.key().toString());

            if (statement.executeUpdate() != 1) {
                throw new SQLException("Unable to update account balance: " + account.owner());
            }
        }
    }

    private EconomyTransaction transaction(TransactionRequest request, TransactionResult result) {
        return new TransactionBuilder()
                .currency(request.currency())
                .source(request.source())
                .target(request.target())
                .amount(request.amount())
                .type(request.type())
                .result(result)
                .timestamp(request.timestamp())
                .build();
    }

    private record LockedAccount(Account account, TransactionType type, BigDecimal balance) { }

    private byte[] uuidToBytes(UUID uuid) {
        byte[] bytes = new byte[16];
        ByteBuffer.wrap(bytes)
                .order(ByteOrder.BIG_ENDIAN)
                .putLong(uuid.getMostSignificantBits())
                .putLong(uuid.getLeastSignificantBits());

        return bytes;
    }

    private UUID bytesToUUID(byte[] bytes) {
        ByteBuffer buffer = ByteBuffer.wrap(bytes);
        return new UUID(buffer.getLong(), buffer.getLong());
    }

    @SuppressWarnings("PatternValidation")
    private Optional<Currency> currency(String input) {
        if (Key.parseable(input)) {
            EconomyService service = EconomyService.service();
            CurrencyManager currencies = service.currencies();

            return currencies.currency(Key.key(input));
        }

        return Optional.empty();
    }
}
