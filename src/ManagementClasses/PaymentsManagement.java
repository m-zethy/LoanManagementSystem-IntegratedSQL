package ManagementClasses;

import DomainClasses.*;
import DataStorageClasses.*;

import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDate;

public class PaymentsManagement {

    private HashMap<Integer, PaymentDetails> paymentsContainer;

    private FileAccountRepository accountDeclarations;
    private IdGenerator idGeneratorDeclaration;

    private LoanAccountManagement loanAccountManagement;

    // Constructor
    public PaymentsManagement(
        LoanAccountManagement loanAccountManagement_temp
    ) {

        paymentsContainer = new HashMap<>();

        accountDeclarations = new FileAccountRepository();
        idGeneratorDeclaration = new IdGenerator();

        loanAccountManagement = loanAccountManagement_temp;

        paymentsContainer.putAll(accountDeclarations.loadPayments());
    }

    // Save payment file
    public void savePaymentFile_temp() {

        accountDeclarations.savePayments(paymentsContainer);
    }

    // Create payment
    public int createPayment(
        int loanAccountID_temp,
        double paymentAmount_temp,
        String paymentMethod_temp
    ) {

        // Check if loan account exists
        LoanAccountDetails loanAccount =
            loanAccountManagement.getLoanAccountByID(loanAccountID_temp);

        if (loanAccount == null) {
            throw new IllegalArgumentException(
                "Loan account does not exist."
            );
        }

        // Check loan status
        if (!loanAccount.getLoanAccountLoanStatus()
                .equalsIgnoreCase("Active")) {

            throw new IllegalArgumentException(
                "Payments can only be recorded for active loan accounts."
            );
        }

        // Validate payment amount
        if (!Double.isFinite(paymentAmount_temp)
                || paymentAmount_temp <= 0) {

            throw new IllegalArgumentException(
                "Payment amount must be greater than zero."
            );
        }

        // Validate payment method
        if (paymentMethod_temp == null
                || paymentMethod_temp.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Please select a payment method."
            );
        }

        // Calculate outstanding balance
        double outstandingBalance =
            getOutstandingBalance(loanAccountID_temp);

        if (outstandingBalance <= 0) {
            throw new IllegalArgumentException(
                "This loan account has already been fully paid."
            );
        }

        if (paymentAmount_temp > outstandingBalance + 0.000001) {
            throw new IllegalArgumentException(
                "Payment exceeds the outstanding balance."
            );
        }

        // Generate payment information
        int paymentID_temp =
            idGeneratorDeclaration.newIdGeneratorPayment();

        int paymentCounter_temp =
            getPaymentCounterPerLoanAccount(loanAccountID_temp) + 1;

        String paymentTitle_temp =
            "Payment " + paymentCounter_temp;

        LocalDate paymentDate_temp = LocalDate.now();

        // Retrieve borrower information from selected loan
        int borrowerID_temp =
            loanAccount.getLoanAccountBorrowerID();

        String borrowerName_temp =
            loanAccount.getLoanAccountBorrowerName();

        // Create payment object
        PaymentDetails newPayment = new PaymentDetails(
            paymentID_temp,
            paymentTitle_temp,
            loanAccountID_temp,
            borrowerID_temp,
            borrowerName_temp,
            paymentCounter_temp,
            paymentAmount_temp,
            paymentDate_temp,
            paymentMethod_temp
        );

        paymentsContainer.put(paymentID_temp, newPayment);

        return paymentID_temp;
    }

    // Retrieve payment by ID
    public PaymentDetails getPaymentByID(int paymentID_temp) {

        return paymentsContainer.get(paymentID_temp);
    }

    // Retrieve payments by loan account ID
    public ArrayList<PaymentDetails> getPaymentsByLoanAccountID(
        int loanAccountID_temp
    ) {

        ArrayList<PaymentDetails> paymentList = new ArrayList<>();

        for (PaymentDetails payment : paymentsContainer.values()) {

            if (payment.getPaymentLoanAccountID() == loanAccountID_temp) {
                paymentList.add(payment);
            }
        }

        return paymentList;
    }

    // Retrieve payments by borrower ID
    public ArrayList<PaymentDetails> getPaymentsByBorrowerID(
        int borrowerID_temp
    ) {

        ArrayList<PaymentDetails> paymentList = new ArrayList<>();

        for (PaymentDetails payment : paymentsContainer.values()) {

            if (payment.getPaymentBorrowerID() == borrowerID_temp) {
                paymentList.add(payment);
            }
        }

        return paymentList;
    }

    // Retrieve all payments
    public ArrayList<PaymentDetails> getAllPayments() {

        return new ArrayList<>(paymentsContainer.values());
    }

    // Calculate total payments for a loan account
    public double getTotalPaymentsPerLoanAccount(
        int loanAccountID_temp
    ) {

        double totalPayments = 0.0;

        for (PaymentDetails payment : paymentsContainer.values()) {

            if (payment.getPaymentLoanAccountID() == loanAccountID_temp) {

                totalPayments += payment.getPaymentAmount();
            }
        }

        return totalPayments;
    }

    // Calculate outstanding balance
    public double getOutstandingBalance(int loanAccountID_temp) {

        LoanAccountDetails loanAccount =
            loanAccountManagement.getLoanAccountByID(loanAccountID_temp);

        if (loanAccount == null) {
            return 0.0;
        }

        double totalLoanAmount =
            loanAccount.getLoanAccountFutureValue();

        double totalPayments =
            getTotalPaymentsPerLoanAccount(loanAccountID_temp);

        return Math.max(0.0, totalLoanAmount - totalPayments);
    }

    // Get payment counter for a specific loan account
    public int getPaymentCounterPerLoanAccount(
        int loanAccountID_temp
    ) {

        int counter = 0;

        for (PaymentDetails payment : paymentsContainer.values()) {

            if (payment.getPaymentLoanAccountID() == loanAccountID_temp) {

                counter++;
            }
        }

        return counter;
    }

    // Get total payment amount across all accounts
    public double getTotalPayments() {

        double totalPayments = 0.0;

        for (PaymentDetails payment : paymentsContainer.values()) {

            totalPayments += payment.getPaymentAmount();
        }

        return totalPayments;
    }

    // Get all payment records
    public HashMap<Integer, PaymentDetails> getPaymentsContainer() {

        return paymentsContainer;
    }
}