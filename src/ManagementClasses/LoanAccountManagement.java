package ManagementClasses;

import DomainClasses.LoanAccountDetails;
import DataStorageClasses.LoanAccountDataManagement;

import java.sql.SQLException;
import java.math.BigDecimal;

import java.util.HashMap;
import java.time.LocalDateTime;

public class LoanAccountManagement {

    private static LoanAccountDataManagement loanAccountDataManagement;
    private static LoanCalculator calculator;

    public LoanAccountManagement() {

        loanAccountDataManagement = new LoanAccountDataManagement();
    }

    public String getLoanAccountStatus(int loanAccountID) throws SQLException {

        LoanAccountDetails loanAccount = loanAccountDataManagement.getLoanAccount(loanAccountID);

        return loanAccount.getLoanAccountLoanStatus();
    }

    public LocalDateTime getLoanAccountDateOfCreation_temp(int loanAccountID) throws SQLException {

        LoanAccountDetails loanAccount = loanAccountDataManagement.getLoanAccount(loanAccountID);

        return loanAccount.getLoanAccountDateOfcreation();
    }

    public BigDecimal getLoanAccountFutureValue_temp(int loanAccountID) throws SQLException {
        
        LoanAccountDetails loanAccount = loanAccountDataManagement.getLoanAccount(loanAccountID);
        
        String loanAccountInterestType = loanAccount.getLoanAccountInterestType();
        BigDecimal loanAccountPrincipalAmount = loanAccount.getLoanAccountPrincipalAmount();
        BigDecimal loanAccountInterestRate = loanAccount.getLoanAccountInterestRate();
        BigDecimal loanAccountNumberInYears = loanAccount.getLoanAccountNumberInYears();
        
        calculator = new LoanCalculator();
        
        BigDecimal loanAccountFutureValue;
        if (loanAccountInterestType.toLowerCase().contains("simple")) {
        
            loanAccountFutureValue = calculator.calculateSimpleInterestFV(
                    loanAccountPrincipalAmount, 
                    loanAccountInterestRate, 
                    loanAccountNumberInYears
            );
        } else if (loanAccountInterestType.toLowerCase().contains("compound")) {
        
            loanAccountFutureValue = calculator.calculateCompoundInterestFV(
                    loanAccountPrincipalAmount, 
                    loanAccountInterestRate, 
                    loanAccountNumberInYears
            );
        } else throw new SQLException("Failed to retrieve proper interest type.");

        return loanAccountFutureValue;
    }

    public int createLoanAccount(
        int loanAccountBorrowerID_temp,
        BigDecimal loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        BigDecimal loanAccountInterestRate_temp,
        BigDecimal loanAccountNumberInYears_temp
    ) throws SQLException {
        
        calculator = new LoanCalculator();
        
        BigDecimal loanAccountOutstandingBalance = null;
        if (loanAccountInterestType_temp.toLowerCase().contains("simple")) {
        
            calculator.calculateSimpleInterestFV(
                    loanAccountPrincipalAmount_temp, 
                    loanAccountInterestRate_temp, 
                    loanAccountNumberInYears_temp
            );
        } else if (loanAccountInterestType_temp.toLowerCase().contains("compound")) {
        
            calculator.calculateCompoundInterestFV(
                    loanAccountPrincipalAmount_temp, 
                    loanAccountInterestRate_temp, 
                    loanAccountNumberInYears_temp
            );
        } else throw new IllegalArgumentException("Interest type is not under option.");
        
        int loanAccountID_temp = loanAccountDataManagement.insertLoanAccount(
                loanAccountBorrowerID_temp, 
                loanAccountPrincipalAmount_temp, 
                loanAccountInterestType_temp, 
                loanAccountInterestRate_temp, 
                loanAccountNumberInYears_temp,
                loanAccountOutstandingBalance
        );

        return loanAccountID_temp;
    }

    public LoanAccountDetails getLoanAccountByID(int loanAccountID_temp) throws SQLException {

        return loanAccountDataManagement.getLoanAccount(loanAccountID_temp);
    }

    public void deleteLoanAccountDetails(int loanAccountID_temp) throws SQLException {

        loanAccountDataManagement.deleteLoanAccount(loanAccountID_temp);
    }

    public void changeLoanAccountStatus(int loanAccountID_temp, String newLoanAccountStatus) throws SQLException {

        loanAccountDataManagement.updateLoanAccountStatus(loanAccountID_temp, newLoanAccountStatus, "SYSTEM");
    }

    public HashMap<Integer, LoanAccountDetails> getAllLoanAccounts() throws SQLException {

        return loanAccountDataManagement.getLoanAccountsDatabase();
    }
}
