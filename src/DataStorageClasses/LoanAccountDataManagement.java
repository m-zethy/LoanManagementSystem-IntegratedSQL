package DataStorageClasses;


// IMPORT PACKAGES =========================================================== //
import DomainClasses.LoanAccountDetails;
import Database.DatabaseConnection;


// IMPORT JAVA LIBRARY (SQL) ================================================= //
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Timestamp;


// IMPORT JAVA LIBRARY ======================================================= //
import java.util.HashMap;
import java.time.LocalDateTime;
import java.math.BigDecimal;


// MAIN CLASS ================================================================ //
public class LoanAccountDataManagement {
    
    // MAIN VARIABLES ======================================================== //
    HashMap<Integer, LoanAccountDetails> loanAccountContainer;
    LoanAccountDetails loanAccount;
    
    // CONSTRUCTOR =========================================================== //
    public LoanAccountDataManagement() {}
    
    // GETTER METHODS ======================================================== //
    public HashMap<Integer, LoanAccountDetails> getLoanAccountsDatabase() throws SQLException {
        
        loanAccountContainer = new HashMap<>();
        
        String sql = """
                     SELECT *
                     FROM loanAccounts
                     """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet result = pstmt.executeQuery()
        ) {
        
            while (result.next()) {
            
                int loanAccountID = result.getInt("loanAccountID");
                int loanAccountBorrowerID = result.getInt("loanAccountBorrowerID");
                BigDecimal loanAccountPrincipalAmount = result.getBigDecimal("loanAccountPrincipalAmount");
                String loanAccountInterestType = result.getString("loanAccountInterestType");
                BigDecimal loanAccountInterestRate = result.getBigDecimal("loanAccountInterestRate");
                BigDecimal loanAccountNumberInYears = result.getBigDecimal("loanAccountNumberInYears");
                
                Timestamp sqlLoanAccountDateOfCreation = result.getTimestamp("loanAccountDateOfCreation");
                LocalDateTime loanAccountDateOfCreation = (sqlLoanAccountDateOfCreation != null) ? sqlLoanAccountDateOfCreation.toLocalDateTime() : null;
                
                String loanAccountStatus = result.getString("loanAccountStatus");
                
                Timestamp sqlLoanAccountDateOfUpdate = result.getTimestamp("loanAccountLatestUpdate");
                LocalDateTime loanAccountDateOfUpdate = sqlLoanAccountDateOfUpdate.toLocalDateTime();
                
                BigDecimal loanAccountOutstandingBalance = result.getBigDecimal("loanAccountOutstandingBalance");
                
                LoanAccountDetails loanAccount = new LoanAccountDetails(
                        loanAccountID,
                        loanAccountBorrowerID,
                        loanAccountPrincipalAmount,
                        loanAccountInterestType,
                        loanAccountInterestRate,
                        loanAccountNumberInYears,
                        loanAccountDateOfCreation,
                        loanAccountStatus,
                        loanAccountDateOfUpdate,
                        loanAccountOutstandingBalance
                );
                
                loanAccountContainer.put(loanAccountID, loanAccount);
            }
            
            return loanAccountContainer;    
        }
    }
    
    public LoanAccountDetails getLoanAccount(int loanAccountID_temp) throws SQLException {
            
        String sql = """
                     SELECT *
                     FROM loanAccounts
                     WHERE loanAccountID = ?
                     """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql);
        ) {
            
            pstmt.setInt(1, loanAccountID_temp);
            
            try (ResultSet result = pstmt.executeQuery()) {
            
                if (!result.next()) {
            
                    throw new SQLException("Loan account not found.");
                }

                int loanAccountID = result.getInt("loanAccountID");
                int loanAccountBorrowerID = result.getInt("loanAccountBorrowerID");
                BigDecimal loanAccountPrincipalAmount = result.getBigDecimal("loanAccountPrincipalAmount");
                String loanAccountInterestType = result.getString("loanAccountInterestType");
                BigDecimal loanAccountInterestRate = result.getBigDecimal("loanAccountInterestRate");
                BigDecimal loanAccountNumberInYears = result.getBigDecimal("loanAccountNumberInYears");

                Timestamp sqlLoanAccountDateOfCreation = result.getTimestamp("loanAccountDateOfCreation");
                LocalDateTime loanAccountDateOfCreation = (sqlLoanAccountDateOfCreation != null) ? sqlLoanAccountDateOfCreation.toLocalDateTime() : null;

                String loanAccountStatus = result.getString("loanAccountStatus");

                Timestamp sqlLoanAccountDateOfUpdate = result.getTimestamp("loanAccountLatestUpdate");
                LocalDateTime loanAccountDateOfUpdate = sqlLoanAccountDateOfUpdate.toLocalDateTime();

                BigDecimal loanAccountOutstandingBalance = result.getBigDecimal("loanAccountOutstandingBalance");

                loanAccount = new LoanAccountDetails(
                        loanAccountID,
                        loanAccountBorrowerID,
                        loanAccountPrincipalAmount,
                        loanAccountInterestType,
                        loanAccountInterestRate,
                        loanAccountNumberInYears,
                        loanAccountDateOfCreation,
                        loanAccountStatus,
                        loanAccountDateOfUpdate,
                        loanAccountOutstandingBalance
                );

                return loanAccount;
            }
        }
    }
    
    
    // INSERT & DELETE METHODS  ============================================== //
    public int insertLoanAccount(
            int loanAccountBorrowerID_temp,
            BigDecimal loanAccountPrincipalAmount_temp,
            String loanAccountInterestType_temp,
            BigDecimal loanAccountInterestRate_temp,
            BigDecimal loanAccountNumberInYears_temp,
            BigDecimal loanAccountOutstandingBalance_temp
    ) throws SQLException {
        
        String sql_0 = """
                       INSERT INTO loanAccounts (
                            loanAccountBorrowerID,
                            loanAccountPrincipalAmount,
                            loanAccountInterestType,
                            loanAccountInterestRate,
                            loanAccountNumberInYears,
                            loanAccountOutstandingBalance
                       ) VALUES (?, ?, ?, ?, ?, ?)
                       """;
        
        try (Connection connection = DatabaseConnection.getConnection()) {
        
            connection.setAutoCommit(false);
            
            try {
                
                int generatedKey;
                try (PreparedStatement pstmt = connection.prepareStatement(sql_0, Statement.RETURN_GENERATED_KEYS)) {
                
                    pstmt.setInt(1, loanAccountBorrowerID_temp);
                    pstmt.setBigDecimal(2, loanAccountPrincipalAmount_temp);
                    pstmt.setString(3, loanAccountInterestType_temp);
                    pstmt.setBigDecimal(4, loanAccountInterestRate_temp);
                    pstmt.setBigDecimal(5, loanAccountNumberInYears_temp);
                    pstmt.setBigDecimal(6, loanAccountOutstandingBalance_temp);
                    pstmt.executeUpdate();
                    
                    try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    
                        if (!generatedKeys.next()) {
                        
                            throw new SQLException("Failed to generate unique key ID.");
                        }
                        
                        generatedKey = generatedKeys.getInt(1);
                    }
                }
                
                connection.commit();
                
                BorrowerDataManagement borrowerDataManagement = new BorrowerDataManagement();
                borrowerDataManagement.updateBorrowerStatus(loanAccountBorrowerID_temp, "ACTIVE", "SYSTEM");
                
                return generatedKey;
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
    
    public void deleteLoanAccount(int loanAccountID_temp) throws SQLException {
    
        String sql = """
                     DELETE FROM loanAccounts
                     WHERE loanAccount = ?
                     """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)
        ) {
        
            pstmt.setInt(1, loanAccountID_temp);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected == 0) {
            
                throw new SQLException("Loan account not found to be deleted.");
            }
        }
    }
    
    
    // UPDATE METHODS ======================================================== //
    public void updateLoanAccountFieldValue(String loanAccountField_temp, int loanAccountID_temp, String newloanAccountFieldValue_temp, String modifiedBy_temp) throws SQLException {
    
        if (!java.util.Set.of(
                "loanAccountBorrowerID",
                "loanAccountPrincipalAmount",
                "loanAccountInterestType",
                "loanAccountInterestRate",
                "loanAccountNumberInYears"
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
                
                if (loanAccountField_temp.equalsIgnoreCase("loanAccountBorrowerID")) {
                
                    if (Integer.parseInt(oldValue) == Integer.parseInt(newloanAccountFieldValue_temp)) {
                
                        connection.rollback();
                        return;
                    }
                } else if (loanAccountField_temp.equalsIgnoreCase("loanAccountInterestType") || loanAccountField_temp.equalsIgnoreCase("loanAccountStatus")) {
                
                    if (java.util.Objects.equals(oldValue, newloanAccountFieldValue_temp)) {
                
                        connection.rollback();
                        return;
                    }
                } else {
                
                    if (new BigDecimal(oldValue).compareTo(new BigDecimal(newloanAccountFieldValue_temp)) == 0) {
                
                        connection.rollback();
                        return;
                    }
                }
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql_1)) {
                
                    pstmt.setInt(2, loanAccountID_temp);
                    
                    if (loanAccountField_temp.equalsIgnoreCase("loanAccountBorrowerID")) pstmt.setInt(1, Integer.parseInt(newloanAccountFieldValue_temp));
                    else if (loanAccountField_temp.equalsIgnoreCase("loanAccountInterestType") || loanAccountField_temp.equalsIgnoreCase("loanAccountStatus")) pstmt.setString(1, newloanAccountFieldValue_temp);
                    else pstmt.setBigDecimal(1, new BigDecimal(newloanAccountFieldValue_temp));
                    
                    int rowsAffected = pstmt.executeUpdate();
                
                    if (rowsAffected == 0) {
                    
                        throw new SQLException("Failed to update " + loanAccountField_temp + ".");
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
    
    public void updateLoanAccountStatus(int loanAccountID_temp, String newLoanAccountStatus_temp, String modifiedBy_temp) throws SQLException {
        
        String sql_0 = """
                       SELECT loanAccountStatus
                       FROM loanAccount
                       WHERE loanAccountID = ?
                       FOR UPDATE
                       """;
        
        String sql_1 = """
                       UPDATE loanAccounts
                       SET loanAccountStatus = ?
                       WHERE loanAccountID = ?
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
                        
                        oldValue = result.getString("loanAccountStatus");
                    }

                }
                
                if (java.util.Objects.equals(oldValue, newLoanAccountStatus_temp)) {
                
                    connection.rollback();
                    return;
                }
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql_1)) {
                
                    pstmt.setInt(2, loanAccountID_temp);
                    pstmt.setString(1, newLoanAccountStatus_temp);
                    
                    int rowsAffected = pstmt.executeUpdate();
                
                    if (rowsAffected == 0) {
                    
                        throw new SQLException("Failed to update loan account status.");
                    }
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
    
    public void updateLoanAccountOutstandingBalance(int loanAccountID_temp, BigDecimal newLoanAccountOutstandingBalance_temp) throws SQLException {
        
        String sql_1 = """
                       UPDATE loanAccounts
                       SET loanAccountOutstandingBalance = ?
                       WHERE loanAccountID = ?
                       """;
        
        try (Connection connection = DatabaseConnection.getConnection()) {
        
            connection.setAutoCommit(false);
            
            try {
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql_1)) {
                
                    pstmt.setInt(2, loanAccountID_temp);
                    pstmt.setBigDecimal(1, newLoanAccountOutstandingBalance_temp);
                    
                    int rowsAffected = pstmt.executeUpdate();
                
                    if (rowsAffected == 0) {
                    
                        throw new SQLException("Failed to update loan account outstanding balance.");
                    }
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
