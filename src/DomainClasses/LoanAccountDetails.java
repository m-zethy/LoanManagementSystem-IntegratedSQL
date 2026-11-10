
package DomainClasses;

import ManagementClasses.LoanCalculator;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.io.Serializable;

public class LoanAccountDetails implements Serializable {

    private static final long serialVersionUID = 1L;

    // Input Variables
    private int loanAccountID = 0;
    private int loanAccountBorrowerID = 0;
    private BigDecimal loanAccountPrincipalAmount;
    private String loanAccountInterestType = "";
    private BigDecimal loanAccountInterestRate;
    private BigDecimal loanAccountNumberInYears;
    private LocalDateTime loanAccountDateOfCreation;
    private String loanAccountLoanStatus = "";
    private LocalDateTime loanAccountDateOfUpdate;
    private BigDecimal loanAccountOutstandingBalance;

    // Output Variables
    private BigDecimal loanAccountFutureValue;
    private BigDecimal loanAccountAccumalatedInterest;

    public LoanAccountDetails(
        int loanAccountID_temp,
        int loanAccountBorrowerID_temp,
        BigDecimal loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        BigDecimal loanAccountInterestRate_temp,
        BigDecimal loanAccountNumberInYears_temp,
        LocalDateTime loanAccountDateOfStart_temp,
        String loanAccountLoanStatus_temp,
        LocalDateTime loanAccountDateOfUpdate_temp,
        BigDecimal loanAccountOutstandingBalance_temp
    ) {

        // Store input values
        loanAccountID = loanAccountID_temp;
        loanAccountBorrowerID = loanAccountBorrowerID_temp;
        loanAccountPrincipalAmount = loanAccountPrincipalAmount_temp;
        loanAccountInterestType = loanAccountInterestType_temp;
        loanAccountInterestRate = loanAccountInterestRate_temp;
        loanAccountNumberInYears = loanAccountNumberInYears_temp;
        loanAccountDateOfCreation = loanAccountDateOfStart_temp;
        loanAccountLoanStatus = loanAccountLoanStatus_temp;
        loanAccountDateOfUpdate = loanAccountDateOfUpdate_temp;
        loanAccountOutstandingBalance = loanAccountOutstandingBalance_temp;  
        
        
        LoanCalculator calculator = new LoanCalculator();

        if (loanAccountInterestType_temp.toLowerCase().contains("simple")) {

            loanAccountFutureValue = calculator.calculateSimpleInterestFV(loanAccountPrincipalAmount_temp, loanAccountInterestRate_temp, loanAccountNumberInYears_temp);
            loanAccountAccumalatedInterest = calculator.calculateSimpleInterest(loanAccountPrincipalAmount_temp, loanAccountInterestRate_temp, loanAccountNumberInYears_temp);
        } else if (loanAccountInterestType_temp.toLowerCase().contains("compound")) {

            loanAccountFutureValue = calculator.calculateCompoundInterestFV(loanAccountPrincipalAmount_temp, loanAccountInterestRate_temp, loanAccountNumberInYears_temp);
            loanAccountAccumalatedInterest = calculator.calculateCompoundInterest(loanAccountPrincipalAmount_temp, loanAccountInterestRate_temp, loanAccountNumberInYears_temp);
        } else {

            loanAccountFutureValue = null;
            loanAccountAccumalatedInterest = null;
        }
    }

    // Loan Account ID
    public int getLoanAccountID() {
        return loanAccountID;
    }

    // Borrower ID
    public int getLoanAccountBorrowerID() {
        return loanAccountBorrowerID;
    }

    // Principal Amount
    public BigDecimal getLoanAccountPrincipalAmount() {
        return loanAccountPrincipalAmount;
    }

    // Interest Type
    public String getLoanAccountInterestType() {
        return loanAccountInterestType;
    }

    // Interest Rate
    public BigDecimal getLoanAccountInterestRate() {
        return loanAccountInterestRate;
    }

    // Time Number
    public BigDecimal getLoanAccountNumberInYears() {
        return loanAccountNumberInYears;
    }

    // Date of Start
    public LocalDateTime getLoanAccountDateOfcreation() {
        return loanAccountDateOfCreation;
    }

    // Loan Status
    public String getLoanAccountLoanStatus() {
        return loanAccountLoanStatus;
    }

    // Future Value
    public BigDecimal getLoanAccountOutstandingBalance() {
        return loanAccountOutstandingBalance;
    }
    
    // Future Value
    public BigDecimal getLoanAccountFutureValue() {
        return loanAccountFutureValue;
    }

    // Interest
    public BigDecimal getLoanAccountAccumulatedInterest() {
        return loanAccountAccumalatedInterest;
    }

}
