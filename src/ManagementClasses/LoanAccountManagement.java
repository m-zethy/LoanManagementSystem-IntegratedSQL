package ManagementClasses;

import DomainClasses.LoanAccountDetails;
import DataStorageClasses.*;

import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDate;

public class LoanAccountManagement {

    private HashMap<Integer, LoanAccountDetails> loanAccountsContainer;
    private FileAccountRepository accountDeclarations;
    private IdGenerator idGeneratorDeclaration;

    public LoanAccountManagement() {

        loanAccountsContainer = new HashMap<>();
        accountDeclarations = new FileAccountRepository();
        idGeneratorDeclaration = new IdGenerator();

        loanAccountsContainer.putAll(accountDeclarations.loadLoanAccounts());
    }

    public void saveLoanAccountFile_temp() {
        accountDeclarations.saveLoanAccounts(loanAccountsContainer);
    }

    public String getLoanAccountStatus(int borrowerID) {

        LoanAccountDetails loanAccount = loanAccountsContainer.get(borrowerID);

        if (loanAccount == null) {
            return null;
        }

        return loanAccount.getLoanAccountLoanStatus();
    }

    public LocalDate getLoanAccountDate_temp(int borrowerID) {

        LoanAccountDetails loanAccount = loanAccountsContainer.get(borrowerID);

        if (loanAccount == null) {
            return null;
        }

        return loanAccount.getLoanAccountDateOfStart();
    }

    public double getLoanAccountFV_temp(int borrowerID) {

        LoanAccountDetails loanAccount = loanAccountsContainer.get(borrowerID);

        if (loanAccount == null) {
            return 0.0;
        }

        return loanAccount.getLoanAccountFutureValue();
    }

    public int createLoanAccount(
        int loanAccountBorrowerID_temp,
        String loanAccountBorrowerName_temp,
        double loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        double loanAccountInterestRate_temp,
        double loanAccountTimeNumber_temp,
        String loanAccountTimeType_temp,
        LocalDate loanAccountDateOfStart_temp,
        String loanAccountLoanStatus_temp
    ) {

        int loanAccountID_temp = idGeneratorDeclaration.newIdGeneratorLoanAccount();

        LoanAccountDetails newLoanAccount = new LoanAccountDetails(
            loanAccountID_temp,
            loanAccountBorrowerID_temp,
            loanAccountBorrowerName_temp,
            loanAccountPrincipalAmount_temp,
            loanAccountInterestType_temp,
            loanAccountInterestRate_temp,
            loanAccountTimeNumber_temp,
            loanAccountTimeType_temp,
            loanAccountDateOfStart_temp,
            loanAccountLoanStatus_temp
        );

        loanAccountsContainer.put(loanAccountID_temp, newLoanAccount);

        return loanAccountID_temp;
    }

    public LoanAccountDetails getLoanAccountByID(int loanAccountID_temp) {

        return loanAccountsContainer.get(loanAccountID_temp);
    }

    public ArrayList<LoanAccountDetails> getLoanAccountByBorrowerID(
        int loanAccountBorrowerID_temp
    ) {

        ArrayList<LoanAccountDetails> listOfLoanAccounts = new ArrayList<>();

        for (LoanAccountDetails loanAccount : loanAccountsContainer.values()) {

            int loanAccountBorrowerID = loanAccount.getLoanAccountBorrowerID();

            if (loanAccountBorrowerID == loanAccountBorrowerID_temp) {
                listOfLoanAccounts.add(loanAccount);
            }
        }

        return listOfLoanAccounts;
    }

    public void deleteLoanAccountDetails(int loanAccountID_temp) {

        if (!loanAccountsContainer.containsKey(loanAccountID_temp)) {
            // Notification Alert --- //
            return;
        }

        loanAccountsContainer.remove(loanAccountID_temp);
    }

    public void changeLoanAccountStatus(
        int loanAccountID_temp,
        String newLoanAccountStatus
    ) {

        if (!loanAccountsContainer.containsKey(loanAccountID_temp)) {
            // Notification Alert --- //
            return;
        }

        LoanAccountDetails loanAccount = loanAccountsContainer.get(loanAccountID_temp);

        loanAccount.setLoanAccountLoanStatus(newLoanAccountStatus);
    }

    public HashMap<Integer, LoanAccountDetails> getAllLoanAccounts() {

        return loanAccountsContainer;
    }
}
