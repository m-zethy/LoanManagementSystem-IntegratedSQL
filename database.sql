/* 
CREATE DATABASE IF NOT EXISTS loaning_system;
*/

USE loaning_system;

/*
DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS loanAccounts;
DROP TABLE IF EXISTS borrowers;

CREATE TABLE IF NOT EXISTS borrowers (
    borrowerID INT AUTO_INCREMENT PRIMARY KEY,
    borrowerName VARCHAR(100) NOT NULL,
    borrowerBirthday DATE NOT NULL,
    borrowerGender CHAR(1),
    borrowerAddress VARCHAR(255),
    borrowerPhoneNo VARCHAR(20) NOT NULL,
    borrowerEmailAddress VARCHAR(50),
    borrowerStatus VARCHAR(30) NOT NULL,
    borrowerDateOfCreation DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS loanAccounts (
    loanAccountID INT AUTO_INCREMENT PRIMARY KEY,
    loanAccountBorrowerID INT NOT NULL,
    loanAccountPrincipalAmount DECIMAL(12, 2) NOT NULL,
    loanAccountInterestType VARCHAR(20) NOT NULL,
    loanAccountInterestRate DECIMAL(5, 2) NOT NULL,
    loanAccountNumberInYears DECIMAL(5, 2) NOT NULL,
    loanAccountDateOfCreation DATE NOT NULL,
    loanAccountStatus VARCHAR(30) NOT NULL,

    FOREIGN KEY (loanAccountBorrowerID)
        REFERENCES borrowers(borrowerID)
);

CREATE TABLE IF NOT EXISTS payments (
    paymentID INT AUTO_INCREMENT PRIMARY KEY,
    paymentTitle VARCHAR(100) NOT NULL,
    paymentLoanAccountID INT NOT NULL,
    paymentAmount DECIMAL(12, 2) NOT NULL,
    paymentDate DATETIME NOT NULL,
    paymentMethod VARCHAR(30) NOT NULL,

    FOREIGN KEY (paymentLoanAccountID)
        REFERENCES loanAccounts(loanAccountID)
);

SHOW TABLES;

DESCRIBE borrowers;
DESCRIBE loanAccounts;
DESCRIBE payments;

INSERT INTO borrowers (
    borrowerName,
    borrowerBirthday,
    borrowerGender,
    borrowerAddress,
    borrowerPhoneNo,
    borrowerEmailAddress,
    borrowerStatus,
    borrowerDateOfCreation
) VALUES (
    'John Smith',
    '2000-05-15',
    'M',
    'Bulacan, Philippines',
    '09123456789',
    'john@example.com',
    'ACTIVE',
    '2026-11-07'
), (
    'Matias Zack',
    '2008-01-21',
    'M',
    'Bulacan, Philippines',
    '09123456789',
    'matias@example.com',
    'ACTIVE',
    '2026-11-07'
), (
    'Shiela Malorie',
    '2006-08-28',
    'F',
    'Bulacan, Philippines',
    '09123456789',
    'shiela@example.com',
    'ACTIVE',
    '2026-11-07'
);

INSERT INTO loanAccounts (
    loanAccountBorrowerID,
    loanAccountPrincipalAmount,
    loanAccountInterestType,
    loanAccountInterestRate,
    loanAccountNumberInYears,
    loanAccountDateOfCreation,
    loanAccountStatus
)
VALUES (
    1,
    10000.00,
    'SIMPLE',
    5.00,
    2.00,
    '2026-11-07',
    'ACTIVE'
), (
    2,
    20000.00,
    'SIMPLE',
    3.00,
    10.00,
    '2026-11-07',
    'ACTIVE'
), (
    1,
    30000.00,
    'SIMPLE',
    2.00,
    2.00,
    '2026-11-07',
    'ACTIVE'
), (
    3,
    5000.00,
    'SIMPLE',
    7.00,
    3.00,
    '2026-11-07',
    'ACTIVE'
), (
    1,
    3000.00,
    'SIMPLE',
    5.00,
    5.00,
    '2026-11-07',
    'ACTIVE'
);

INSERT INTO payments (
    paymentTitle,
    paymentLoanAccountID,
    paymentAmount,
    paymentDate,
    paymentMethod
)
VALUES (
    'First Monthly Payment',
    1,
    500.00,
    '2026-12-07',
    'CASH'
), ('Second Monthly Payment',
    1,
    1500.00,
    '2026-12-07',
    'CASH'
), ('First Monthly Payment',
    2,
    5000.00,
    '2026-12-07',
    'CASH'
), ('Third Monthly Payment',
    1,
    5000.00,
    '2026-12-07',
    'CASH'
), ('Second Monthly Payment',
    2,
    10000.00,
    '2026-12-07',
    'CASH'
), ('First Monthly Payment',
    3,
    3000.00,
    '2026-12-07',
    'CASH'
), ('First Monthly Payment',
    4,
    1000.00,
    '2026-12-07',
    'CASH'
), ('Fourth Monthly Payment',
    1,
    500.00,
    '2026-12-07',
    'CASH'
), ('First Monthly Payment',
    5,
    5000.00,
    '2026-12-07',
    'CASH'
), ('Second Monthly Payment',
    5,
    1000.00,
    '2026-12-07',
    'CASH'
);
*/

SHOW CREATE TABLE payment_audit_logs;

DESCRIBE payment_change_sets;
DESCRIBE payment_audit_logs;

DESCRIBE borrowers;
DESCRIBE loanAccounts;
DESCRIBE payments;


