CREATE SCHEMA `economy`;
USE `economy`;

CREATE TABLE `accounts` (
    `uuid`      BINARY(16)      NOT NULL,
    `currency`  VARCHAR(100)    NOT NULL,
    `balance`   DOUBLE          NOT NULL,
    `version`   BIGINT          NOT NULL DEFAULT 1,

    PRIMARY KEY (`uuid`, `currency`),
    INDEX idx_accounts_currency_balance (`currency`, `balance`)
) ENGINE = InnoDB, DEFAULT CHARSET = utf8;

CREATE TABLE `transactions` (
    `uuid`      BINARY(16)      NOT NULL,
    `currency`  VARCHAR(100)    NOT NULL,
    `source`    BINARY(16),
    `target`    BINARY(16)      NOT NULL,
    `amount`    DOUBLE          NOT NULL,
    `type`      INT             NOT NULL,
    `result`    INT             NOT NULL,
    `timestamp` TIMESTAMP       NOT NULL,

    PRIMARY KEY (`uuid`),
    INDEX idx_transactions_source (`source`, `currency`, `timestamp`),
    INDEX idx_transactions_target (`target`, `currency`, `timestamp`)
) ENGINE = InnoDB, DEFAULT CHARSET = utf8;