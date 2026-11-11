package DataStorageClasses;

import Database.*;
import DomainClasses.LoanAccountDetails;
import DataStorageClasses.LoanAccountDataManagement;
import DomainClasses.PaymentDetails;

import Database.DatabaseConnection;
import ManagementClasses.LoanCalculator;
import java.io.EOFException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.HashMap;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PaymentDataManagement {
    
    HashMap<Integer, PaymentDetails> paymentContainer;
    PaymentDetails payment;
    
    // Constructor ----- //
    public PaymentDataManagement() {}
    
    // GET Methods ----- //
    public HashMap<Integer, PaymentDetails> getPaymentsDatabase() throws SQLException {
        
        paymentContainer = new HashMap<>();
        
        String sql = """
                     SELECT
                        p.paymentID,
                        p.paymentTitle,
                        p.paymentLoanAccountID,
                        l.loanAccountBorrowerID,
                        p.paymentAmount,
                        p.paymentDateOfCreation,
                        p.paymentMethod
                     FROM payments AS p
                     LEFT JOIN loanAccounts AS l
                        ON p.paymentLoanAccountID = l.loanAccountID
                     """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet result = pstmt.executeQuery()
        ) {
        
            while (result.next()) {
            
                int paymentID = result.getInt("paymentID");
                String paymentTitle = result.getString("paymentTitle");
                int paymentLoanAccountID = result.getInt("paymentLoanAccountID");
                int paymentBorrowerID = result.getInt("loanAccountBorrowerID");
                BigDecimal paymentAmount = result.getBigDecimal("paymentAmount");
                
                Timestamp sqlPaymentDateOfCreation = result.getTimestamp("paymentDateOfCreation");
                LocalDateTime paymentDateOfCreation = (sqlPaymentDateOfCreation != null) ? sqlPaymentDateOfCreation.toLocalDateTime() : null;
                
                String paymentMethod = result.getString("paymentMethod");
                
                PaymentDetails payment = new PaymentDetails(
                        paymentID,
                        paymentTitle,
                        paymentLoanAccountID,
                        paymentBorrowerID,
                        paymentAmount,
                        paymentDateOfCreation,
                        paymentMethod
                );
                
                paymentContainer.put(paymentID, payment);
            }
            
            return paymentContainer;    
        }
    }
    
    public PaymentDetails getPayment(int paymentID_temp) throws SQLException {
            
        String sql = """
                     SELECT
                        p.paymentID,
                        p.paymentTitle,
                        p.paymentLoanAccountID,
                        l.loanAccountBorrowerID,
                        p.paymentAmount,
                        p.paymentDateOfCreation,
                        p.paymentMethod
                     FROM payments AS p
                     LEFT JOIN loanAccounts AS l
                        ON p.paymentLoanAccountID = l.loanAccountID
                     WHERE paymentID = ?
                     """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql);
        ) {
            
            pstmt.setInt(1, paymentID_temp);
            
            try (ResultSet result = pstmt.executeQuery()) {
            
                if (!result.next()) {
            
                    throw new SQLException("Payment not found.");
                }

                int paymentID = result.getInt("paymentID");
                String paymentTitle = result.getString("paymentTitle");
                int paymentLoanAccountID = result.getInt("paymentLoanAccountID");
                int paymentBorrowerID = result.getInt("loanAccountBorrowerID");
                BigDecimal paymentAmount = result.getBigDecimal("paymentAmount");

                Timestamp sqlPaymentDateOfCreation = result.getTimestamp("paymentDateOfCreation");
                LocalDateTime paymentDateOfCreation = (sqlPaymentDateOfCreation != null) ? sqlPaymentDateOfCreation.toLocalDateTime() : null;

                String paymentMethod = result.getString("paymentMethod");

                payment = new PaymentDetails(
                        paymentID,
                        paymentTitle,
                        paymentLoanAccountID,
                        paymentBorrowerID,
                        paymentAmount,
                        paymentDateOfCreation,
                        paymentMethod
                );

                return payment;
            }
        }
    }
    
    public int insertPayment(
            String paymentTitle_temp,
            int paymentLoanAccountID_temp,
            BigDecimal paymentAmount_temp,
            String paymentMethod_temp
            ) throws SQLException {
        
        String sql_0 = """
                       INSERT INTO payments (
                            paymentTitle,
                            paymentLoanAccountID,
                            paymentAmount,
                            paymentMethod
                       ) VALUES (?, ?, ?, ?)
                       """;
        
        String sql_1 = """
                       SELECT loanAccountOutstandingBalance
                       FROM loanAccounts
                       WHERE loanAccountID = ?
                       FOR UPDATE
                       """;
        
        String sql_2 = """
                       UPDATE loanAccounts
                       SET loanAccountOutstandingBalance = ?
                       WHERE loanAccountID = ?
                       """;
        
        try (Connection connection = DatabaseConnection.getConnection()) {
        
            connection.setAutoCommit(false);
            
            try {
                
                int paymentGeneratedKey;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_0, Statement.RETURN_GENERATED_KEYS)) {
                
                    pstmt.setString(1, paymentTitle_temp);
                    pstmt.setInt(2, paymentLoanAccountID_temp);
                    pstmt.setBigDecimal(3, paymentAmount_temp);
                    pstmt.setString(4, paymentMethod_temp);
                    pstmt.executeUpdate();           
                    
                    try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    
                        if (!generatedKeys.next()) {
                        
                            throw new SQLException("Failed to generate key ID.");
                        }
                        
                        paymentGeneratedKey = generatedKeys.getInt(1);
                    }
                }
                
                BigDecimal previousOutstandingBalance;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_1)) {
                    
                    pstmt.setInt(1, paymentLoanAccountID_temp);
                    
                    try (ResultSet result = pstmt.executeQuery()) {
                    
                        if (!result.next()) {
                        
                            throw new SQLException("Failed to retrieve balance.");
                        }
                        
                        previousOutstandingBalance = result.getBigDecimal("loanAccountOutstandingBalance");
                    }
                }
                
                BigDecimal newOutstandingBalance = previousOutstandingBalance.subtract(paymentAmount_temp);
                try (PreparedStatement pstmt = connection.prepareStatement(sql_2)) {                
                    
                    pstmt.setBigDecimal(1, newOutstandingBalance);
                    pstmt.setInt(2, paymentLoanAccountID_temp);
                    int rowsAffected = pstmt.executeUpdate();
                    
                    if (rowsAffected == 0) {
                    
                        throw new SQLException("Failed to update outstanding balance.");
                    }
                }
                
                connection.commit();
                return paymentGeneratedKey;
            } catch (SQLException | RuntimeException e) {
            
                try {
                
                    connection.rollback();
                } catch (SQLException rollBackError) {
                
                    e.addSuppressed(rollBackError);
                }
                
                throw e;
            }
        }
    }
    
    public boolean deletePayment(int paymentID_temp) throws SQLException {
    
        String sql_0 = """
                       SELECT paymentAmount, paymentLoanAccountID
                       FROM payments
                       WHERE paymentID = ?
                       """;
        
        String sql_1 = """
                       SELECT loanAccountOutstandingBalance
                       FROM loanAccounts
                       WHERE loanAccountID = ?
                       """;
        
        String sql_2 = """
                       DELETE FROM payments
                       WHERE paymentID = ?
                       """;
        
        String sql_3 = """
                       UPDATE loanAccounts
                       SET loanAccountOutstandingBalance = ?
                       WHERE loanAccountID = ?
                       """;
        
        try (Connection connection = DatabaseConnection.getConnection()) {
        
            connection.setAutoCommit(false);
            
            try {
            
                BigDecimal amount;
                int loanAccountID;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_0)) {
                
                    pstmt.setInt(1, paymentID_temp);
                                        
                    try (ResultSet result = pstmt.executeQuery()) {
                    
                        if (!result.next()) {
                        
                            throw new SQLException("Payment is not found.");
                        }
                        
                        amount = result.getBigDecimal("paymentAmount");
                        loanAccountID = result.getInt("paymentLoanAccountID");
                    }
                }
                
                BigDecimal previousOutstandingBalance;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_1)) {
                
                    pstmt.setInt(1, loanAccountID);
                    
                    try (ResultSet result = pstmt.executeQuery()) {
                    
                        if (!result.next()) {
                        
                            throw new SQLException("Loan account is not found.");
                        }
                        
                        previousOutstandingBalance = result.getBigDecimal("loanAccountOutstandingBalance");
                    }
                }
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql_2)) {
                
                    pstmt.setInt(1, paymentID_temp);
                    int rowsAffected = pstmt.executeUpdate();
                    
                    if (rowsAffected == 0) {
                    
                        throw  new SQLException("Payment not found to be deleted.");
                    }
                }
                
                BigDecimal newOutstandingBalance = previousOutstandingBalance.subtract(amount);
                try (PreparedStatement pstmt = connection.prepareStatement(sql_3)) {
                
                    pstmt.setBigDecimal(1, newOutstandingBalance);
                    pstmt.setInt(2, loanAccountID);
                    int rowsAffected = pstmt.executeUpdate();
                    
                    if (rowsAffected == 0) {
                    
                        throw  new SQLException("Loan account not found to be changed.");
                    }
                }
                
                connection.commit();
                return true;
            } catch (SQLException | RuntimeException e) {
            
                try {
                
                    connection.rollback();
                } catch (SQLException rollbackError) {
                
                    e.addSuppressed(rollbackError);
                }
                
                throw e;
            }
        }
    }
    
    public void updateLoanAccountFieldValue(String loanAccountField_temp, int loanAccountID_temp, String newloanAccountFieldValue_temp, String modifiedBy_temp) throws SQLException {
    
        if (!java.util.Set.of(
                "loanAccountBorrowerID",
                "loanAccountPrincipalAmount",
                "loanAccountInterestType",
                "loanAccountInterestRate",
                "loanAccountNumberInYears",
                "loanAccountStatus",
                "loanAccountOutstandingBalance"
        ).contains(loanAccountField_temp)) {
        
            throw new IllegalArgumentException("Invalid loan account field.");
        }
        
        String sql_0 = "SELECT " + loanAccountField_temp +
                       """
                       FROM loanAccounts
                       WHERE loanAccountID = ?
                       FOR UPDATE
                       """;

        String sql_1 = "UPDATE loanAccounts SET " + loanAccountField_temp + 
                       """
                           = ?,
                           loanAccountLatestUpdate = CURRENT_TIMESTAMP
                       WHERE loanAccountID = ?
                       """;

        String sql_2 = """
                       INSERT INTO loanAccount_change_sets (
                           LCSLoanAccountID,
                           LCSModifiedBy
                       ) VALUES (?, ?)
                       """;

        String sql_3 = """
                       INSERT INTO loanAccount_audit_logs (
                           LAL_LCSSetID,
                           LALFieldChanged,
                           LALOldValue,
                           LALNewValue
                       ) VALUES (?, ?, ?, ?)
                       """;
        
        try (Connection connection = DatabaseConnection.getConnection()) {
        
            connection.setAutoCommit(false);
            
            try {
                
                String oldValue;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_0)) {
                
                    pstmt.setInt(1, loanAccountID_temp);
                    
                    try (ResultSet result = pstmt.executeQuery()) {
                    
                        if (!result.next()) {
                        
                            throw new SQLException("Loan account not found.");
                        }
                        
                        oldValue = result.getString(loanAccountField_temp);
                    }
                }
                
                if (java.util.Objects.equals(oldValue, newloanAccountFieldValue_temp)) {
                
                    connection.rollback();
                    return;
                }
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql_1)) {
                
                    pstmt.setInt(2, loanAccountID_temp);
                    pstmt.setString(1, newloanAccountFieldValue_temp);
                    
                    int rowsAffected = pstmt.executeUpdate();
                
                    if (rowsAffected == 0) {
                    
                        throw new SQLException("Failed to update " + loanAccountField_temp + " .");
                    }
                }
                
                int generatedKey;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_2, Statement.RETURN_GENERATED_KEYS)) {
                
                    pstmt.setInt(1, loanAccountID_temp);
                    pstmt.setString(2, (modifiedBy_temp == null || modifiedBy_temp.isBlank()) ? null : modifiedBy_temp);
                    pstmt.executeUpdate();
                    
                    try (ResultSet generatedKeys =  pstmt.getGeneratedKeys()) {
                    
                        if (!generatedKeys.next()) {
                        
                            throw new SQLException("Failed to generate change set ID.");
                        }
                        
                        generatedKey = generatedKeys.getInt(1);
                    }
                }
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql_3)) {
                
                    pstmt.setInt(1, generatedKey);
                    pstmt.setString(2, "loanAccount." + loanAccountField_temp);
                    pstmt.setString(3, oldValue);
                    pstmt.setString(4, newloanAccountFieldValue_temp);
                    pstmt.executeUpdate();
                }
                
                connection.commit();
            } catch (SQLException | RuntimeException e) {
            
                try {
                
                    connection.rollback();
                } catch (SQLException rollBackError) {
                
                    e.addSuppressed(rollBackError);
                }
                
                throw e;
            }
        }
    }
    
}
