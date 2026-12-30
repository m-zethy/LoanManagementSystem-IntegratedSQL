-- MySQL dump 10.13  Distrib 8.4.13, for Win64 (x86_64)
--
-- Host: localhost    Database: loaning_system
-- ------------------------------------------------------
-- Server version	8.4.13

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `loaning_system`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `loaning_system` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `loaning_system`;

--
-- Table structure for table `borrower_audit_logs`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `borrower_audit_logs` (
  `BALLogID` int NOT NULL AUTO_INCREMENT,
  `BAL_BCSSetID` int NOT NULL,
  `BALFieldChanged` varchar(100) NOT NULL,
  `BALOldValue` text,
  `BALNewValue` text,
  PRIMARY KEY (`BALLogID`),
  KEY `BAL_BCSSetID` (`BAL_BCSSetID`),
  CONSTRAINT `borrower_audit_logs_ibfk_1` FOREIGN KEY (`BAL_BCSSetID`) REFERENCES `borrower_change_sets` (`BCSSetID`),
  CONSTRAINT `borrower_audit_logs_chk_1` CHECK ((`BALFieldChanged` in (_utf8mb4'borrower.borrowerName',_utf8mb4'borrower.borrowerAddress',_utf8mb4'borrower.borrowerPhoneNo',_utf8mb4'borrower.borrowerEmailAddress')))
) ENGINE=InnoDB AUTO_INCREMENT=120001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `borrower_change_sets`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `borrower_change_sets` (
  `BCSSetID` int NOT NULL AUTO_INCREMENT,
  `BCSBorrowerID` int NOT NULL,
  `BCSDateOfUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `BCSModifiedBy` varchar(50) DEFAULT 'Admin',
  PRIMARY KEY (`BCSSetID`),
  KEY `BCSBorrowerID` (`BCSBorrowerID`),
  CONSTRAINT `borrower_change_sets_ibfk_1` FOREIGN KEY (`BCSBorrowerID`) REFERENCES `borrowers` (`borrowerID`)
) ENGINE=InnoDB AUTO_INCREMENT=110001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `borrowers`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `borrowers` (
  `borrowerID` int NOT NULL AUTO_INCREMENT,
  `borrowerName` varchar(100) NOT NULL,
  `borrowerBirthday` date NOT NULL,
  `borrowerGender` char(1) DEFAULT NULL,
  `borrowerAddress` varchar(255) DEFAULT NULL,
  `borrowerPhoneNo` varchar(20) NOT NULL,
  `borrowerEmailAddress` varchar(50) DEFAULT NULL,
  `borrowerStatus` varchar(30) NOT NULL DEFAULT 'INACTIVE',
  `borrowerDateOfCreation` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `borrowerLatestUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`borrowerID`),
  UNIQUE KEY `uq_borrower_email_address` (`borrowerEmailAddress`),
  CONSTRAINT `chk_borrower_gender` CHECK ((`borrowerGender` in (_utf8mb4'M',_utf8mb4'F'))),
  CONSTRAINT `chk_borrower_status` CHECK ((`borrowerStatus` in (_utf8mb4'ACTIVE',_utf8mb4'INACTIVE')))
) ENGINE=InnoDB AUTO_INCREMENT=100001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `loanAccount_audit_logs`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loanAccount_audit_logs` (
  `LALLogID` int NOT NULL AUTO_INCREMENT,
  `LAL_LCSSetID` int NOT NULL,
  `LALFieldOfChange` varchar(100) NOT NULL,
  `LALOldValue` text,
  `LALNewValue` text,
  PRIMARY KEY (`LALLogID`),
  KEY `LAL_LCSSetID` (`LAL_LCSSetID`),
  CONSTRAINT `loanAccount_audit_logs_ibfk_1` FOREIGN KEY (`LAL_LCSSetID`) REFERENCES `loanAccount_change_sets` (`LCSSetID`),
  CONSTRAINT `chk_loanAccount_fieldOfChange` CHECK ((`LALFieldOfChange` in (_utf8mb4'loanAccount.loanAccountBorrowerID',_utf8mb4'loanAccount.loanAccountPrincipalAmount',_utf8mb4'loanAccount.loanAccountInterestType',_utf8mb4'loanAccount.loanAccountInterestRate',_utf8mb4'loanAccount.loanAccountNumberInYears',_utf8mb4'loanAccount.loanAccountStatus',_utf8mb4'loanAccount.loanAccountOutstandingBalance')))
) ENGINE=InnoDB AUTO_INCREMENT=220001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `loanAccount_change_sets`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loanAccount_change_sets` (
  `LCSSetID` int NOT NULL AUTO_INCREMENT,
  `LCSLoanAccountID` int NOT NULL,
  `LCSDateOfUpdate` datetime DEFAULT CURRENT_TIMESTAMP,
  `LCSModifiedBy` varchar(50) DEFAULT 'Admin',
  PRIMARY KEY (`LCSSetID`),
  KEY `LCSLoanAccountID` (`LCSLoanAccountID`),
  CONSTRAINT `loanAccount_change_sets_ibfk_1` FOREIGN KEY (`LCSLoanAccountID`) REFERENCES `loanAccounts` (`loanAccountID`)
) ENGINE=InnoDB AUTO_INCREMENT=210001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `loanAccounts`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loanAccounts` (
  `loanAccountID` int NOT NULL AUTO_INCREMENT,
  `loanAccountBorrowerID` int NOT NULL,
  `loanAccountPrincipalAmount` decimal(12,2) NOT NULL,
  `loanAccountInterestType` varchar(20) NOT NULL,
  `loanAccountInterestRate` decimal(5,2) NOT NULL,
  `loanAccountNumberInYears` decimal(5,2) NOT NULL,
  `loanAccountDateOfCreation` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `loanAccountStatus` varchar(30) NOT NULL DEFAULT 'ACTIVE',
  `loanAccountLatestUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`loanAccountID`),
  KEY `loanAccountBorrowerID` (`loanAccountBorrowerID`),
  CONSTRAINT `loanaccounts_ibfk_1` FOREIGN KEY (`loanAccountBorrowerID`) REFERENCES `borrowers` (`borrowerID`),
  CONSTRAINT `chk_loan_account_interest_type` CHECK ((`loanAccountInterestType` in (_utf8mb4'SIMPLE',_utf8mb4'COMPOUND'))),
  CONSTRAINT `chk_loan_account_status` CHECK ((`loanAccountStatus` in (_utf8mb4'ACTIVE',_utf8mb4'INACTIVE',_utf8mb4'FULLY PAID')))
) ENGINE=InnoDB AUTO_INCREMENT=200001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `payment_audit_logs`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_audit_logs` (
  `PALLogID` int NOT NULL AUTO_INCREMENT,
  `PAL_PCSSetID` int NOT NULL,
  `PALFieldOfChange` varchar(100) NOT NULL,
  `PALOldValue` text,
  `PALNewValue` text,
  PRIMARY KEY (`PALLogID`),
  KEY `PAL_PCSSetID` (`PAL_PCSSetID`),
  CONSTRAINT `payment_audit_logs_ibfk_1` FOREIGN KEY (`PAL_PCSSetID`) REFERENCES `payment_change_sets` (`PCSSetID`),
  CONSTRAINT `chk_payment_fieldOfChange` CHECK ((`PALFieldOfChange` in (_utf8mb4'payment.paymentTitle',_utf8mb4'payment.paymentLoanAccountID',_utf8mb4'payment.paymentAmount',_utf8mb4'payment.paymentMethod')))
) ENGINE=InnoDB AUTO_INCREMENT=320001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `payment_change_sets`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_change_sets` (
  `PCSSetID` int NOT NULL AUTO_INCREMENT,
  `PCSPaymentID` int NOT NULL,
  `PCSDateOfUpdate` datetime DEFAULT CURRENT_TIMESTAMP,
  `PCSModifiedBy` varchar(50) DEFAULT 'Admin',
  PRIMARY KEY (`PCSSetID`),
  KEY `PCSLoanAccountID` (`PCSPaymentID`),
  CONSTRAINT `payment_change_sets_ibfk_1` FOREIGN KEY (`PCSPaymentID`) REFERENCES `loanAccounts` (`loanAccountID`)
) ENGINE=InnoDB AUTO_INCREMENT=310001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `payments`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payments` (
  `paymentID` int NOT NULL AUTO_INCREMENT,
  `paymentTitle` varchar(100) NOT NULL,
  `paymentLoanAccountID` int NOT NULL,
  `paymentAmount` decimal(12,2) NOT NULL,
  `paymentDateOfCreation` datetime DEFAULT CURRENT_TIMESTAMP,
  `paymentMethod` varchar(30) NOT NULL,
  `paymentLatestUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`paymentID`),
  KEY `paymentLoanAccountID` (`paymentLoanAccountID`),
  CONSTRAINT `payments_ibfk_1` FOREIGN KEY (`paymentLoanAccountID`) REFERENCES `loanAccounts` (`loanAccountID`)
) ENGINE=InnoDB AUTO_INCREMENT=300001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-30 18:02:52
