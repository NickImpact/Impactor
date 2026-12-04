package net.impactdev.impactor.bundled.economy.networking.messages;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.impactdev.impactor.api.core.json.JObject;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import net.impactdev.impactor.api.networking.messages.AbstractMessage;
import net.impactdev.impactor.api.networking.messages.Message;
import net.impactdev.impactor.bundled.economy.transactions.TransactionRequest;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public abstract class TransactionMessage extends AbstractMessage {

    public static final Key REQUEST = Key.key("impactor:transaction");

    protected TransactionMessage(Key key) {
        super(key, UUID.randomUUID());
    }

//    public static Request request(TransactionRequest request) {
//        return new Request(request);
//    }
//
//    public static Response response(UUID request, @Nullable EconomyTransaction transaction) {
//        return new Response(request, transaction);
//    }
//
//    public static final class Request extends TransactionMessage {
//
//        public static final Codec<Request> CODEC = new Codec<>() {
//
//            @Override
//            @SuppressWarnings("PatternValidation")
//            public @NotNull Request decode(UUID uuid, Instant timestamp, @NotNull JsonObject payload) {
//                var service = EconomyService.service();
//
//                Currency currency = this.decode$element(
//                        payload,
//                        "currency",
//                        e -> service.currencies().currency(Key.key(e.getAsString())).orElseThrow()
//                );
//
//                Account source = this.decode$element(payload, "source", e -> {
//                    var id = UUID.fromString(e.getAsString());
//                    return service.accounts().getOrCreate(id).join();
//                });
//
//                Account target = this.decode$element(payload, "target", e -> {
//                    var id = UUID.fromString(e.getAsString());
//                    return service.accounts().getOrCreate(id).join();
//                });
//
//                var amount = this.decode$element(payload, "amount", JsonElement::getAsBigDecimal);
//                var type = this.decode$element(payload, "type", e -> TransactionType.values()[e.getAsInt()]);
//                var instant = this.decode$element(payload, "timestamp", e -> Instant.ofEpochMilli(e.getAsLong()));
//
//                return new Request(new TransactionRequest(currency, source, target, amount, type, instant));
//            }
//
//            @Override
//            protected @NotNull JsonElement encode$payload(@NotNull Request payload) {
//                var request = payload.request;
//                var content = new JObject()
//                        .add("currency", request.currency().key().toString())
//                        .add("source", request.source().owner().toString());
//
//                if (request.target() != null) {
//                    content.add("target", request.target().owner().toString());
//                }
//
//                return content.add("amount", request.amount())
//                        .add("type", request.type().ordinal())
//                        .add("timestamp", request.timestamp().toEpochMilli())
//                        .toJson();
//            }
//        };
//
//        private final TransactionRequest request;
//
//        Request(TransactionRequest request) {
//            super(TransactionMessage.REQUEST);
//            this.request = request;
//        }
//
//        public TransactionRequest payload() {
//            return this.request;
//        }
//
//    }
//
//    public static final class Response extends TransactionMessage implements Message.Response {
//
//        private final UUID request;
//        private final @Nullable EconomyTransaction transaction;
//
//        Response(UUID request, @Nullable EconomyTransaction transaction) {
//            super(TransactionMessage.RESPONSE);
//
//            this.request = request;
//            this.transaction = transaction;
//        }
//
//        @Override
//        public UUID request() {
//            return this.request;
//        }
//
//        public @Nullable EconomyTransaction transaction() {
//            return this.transaction;
//        }
//    }

}
