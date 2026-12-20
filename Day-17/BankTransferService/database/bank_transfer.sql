-- Run this script in MySQL Workbench or the MySQL command line.
CREATE DATABASE IF NOT EXISTS BankTransferDB;
USE BankTransferDB;

DROP PROCEDURE IF EXISTS transfer_funds;

CREATE TABLE IF NOT EXISTS accounts (
    account_id BIGINT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(15,2) NOT NULL,
    CONSTRAINT chk_account_balance CHECK (balance >= 0)
);

INSERT INTO accounts (account_id, account_holder, balance) VALUES
(1001, 'Asha', 10000.00),
(1002, 'Bala', 5000.00),
(1003, 'Charan', 2500.00)
ON DUPLICATE KEY UPDATE
    account_holder = VALUES(account_holder);

DELIMITER //

CREATE PROCEDURE transfer_funds(
    IN p_from_account BIGINT,
    IN p_to_account BIGINT,
    IN p_amount DECIMAL(15,2),
    OUT p_status VARCHAR(100)
)
BEGIN
    DECLARE v_rows INT DEFAULT 0;

    IF p_amount IS NULL OR p_amount <= 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Transfer amount must be greater than zero';
    END IF;

    IF p_from_account = p_to_account THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Source and destination accounts must differ';
    END IF;

    UPDATE accounts
       SET balance = balance - p_amount
     WHERE account_id = p_from_account
       AND balance >= p_amount;

    SET v_rows = ROW_COUNT();

    IF v_rows = 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Source account missing or insufficient balance';
    END IF;

    UPDATE accounts
       SET balance = balance + p_amount
     WHERE account_id = p_to_account;

    SET v_rows = ROW_COUNT();

    IF v_rows = 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Destination account not found';
    END IF;

    SET p_status = 'SUCCESS';
END //

DELIMITER ;
