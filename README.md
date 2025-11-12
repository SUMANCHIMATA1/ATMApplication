Tables ::
//registration table
CREATE TABLE `registration` (
  `Account_Number` int NOT NULL AUTO_INCREMENT,
  `FirstName` varchar(30) NOT NULL,
  `LastName` varchar(30) NOT NULL,
  `Mail` varchar(30) NOT NULL,
  `Mobile` bigint NOT NULL,
  `Pin` int NOT NULL,
  `Balance` int DEFAULT '0',
  PRIMARY KEY (`Account_Number`)
) ;

// Transaction table
CREATE TABLE `transaction` (
  `Account_Number` int NOT NULL,
  `amount` int NOT NULL,
  `transaction_type` varchar(20) NOT NULL,
  `Date_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `Balance` int DEFAULT NULL
);

// Trigger

CREATE TRIGGER trg_after_balance_update
AFTER UPDATE ON registration
FOR EACH ROW
BEGIN
    DECLARE amt INT;

    IF NEW.Balance > OLD.Balance THEN
        SET amt = NEW.Balance - OLD.Balance;
        INSERT INTO transaction (Account_Number, amount, transaction_type,Balance)
        VALUES (NEW.Account_Number, amt, 'Deposit',New.Balance);

    ELSEIF NEW.Balance < OLD.Balance THEN
        SET amt = OLD.Balance - NEW.Balance;
        INSERT INTO transaction (Account_Number, amount, transaction_type,Balance)
        VALUES (NEW.Account_Number, amt, 'Withdraw',New.Balance);
    END IF;

END$$
DELIMITER ;



