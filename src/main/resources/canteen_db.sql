-- Tạo database
CREATE DATABASE canteen_db;

-- Sử dụng database
USE canteen_db;


CREATE TABLE wallet (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    balance DECIMAL(15,2) NOT NULL
);

CREATE TABLE transaction_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    amount DECIMAL(15,2) NOT NULL,

    wallet_id BIGINT,

    CONSTRAINT fk_transaction_wallet
    FOREIGN KEY (wallet_id)
    REFERENCES wallet(id)
    ON DELETE CASCADE
);


CREATE TABLE system_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    message VARCHAR(255)
);

-- Wallet mẫu
INSERT INTO wallet(balance)
VALUES
(500000),
(300000),
(1000000);

-- Transaction mẫu
INSERT INTO transaction_history(amount, wallet_id)
VALUES
(50000, 1),
(20000, 1),
(100000, 2),
(150000, 3);

-- Log mẫu
INSERT INTO system_log(message)
VALUES
('System started'),
('Transfer success'),
('Transfer failed');

SELECT * FROM wallet;
SELECT * FROM transaction_history