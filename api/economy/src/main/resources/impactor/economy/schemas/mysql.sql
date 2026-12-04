CREATE TABLE `{prefix}_accounts` (
    `uuid`      BINARY(16)      NOT NULL,
    `currency`  VARCHAR(100)    NOT NULL,
    `balance`   DOUBLE          NOT NULL,
    `virtual`   BOOLEAN         NOT NULL DEFAULT FALSE,

    PRIMARY KEY (`uuid`, `currency`)
) DEFAULT CHARSET = utf8;

CREATE TABLE `{prefix}_transactions` (
    `currency`  VARCHAR(100)    NOT NULL,
    `requestor` BINARY(16)      NOT NULL,
    `recipient` BINARY(16),
    `amount`    DOUBLE          NOT NULL,
    `type`      INT             NOT NULL,
    `result`    INT             NOT NULL,
    `timestamp` TIMESTAMP       NOT NULL,

    FOREIGN KEY (`requestor`) REFERENCES `{prefix}_accounts` (`uuid`)
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    FOREIGN KEY (`recipient`) REFERENCES `{prefix}_accounts` (`uuid`)
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
) DEFAULT CHARSET = utf8;