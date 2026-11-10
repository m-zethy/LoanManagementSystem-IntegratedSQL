package DataStorageClasses;

import DomainClasses.*;
import java.io.*;
import java.nio.file.*;
import java.util.HashMap;

public class FileAccountRepository {

    private final String borrowerFile = "data/borrowers.dat";
    private final String loanAccountFile = "data/loanAccounts.dat";
    private final String paymentFile = "data/payments.dat";

    // Constructor
    public FileAccountRepository() {
        try {
            Files.createDirectories(Paths.get("data"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==========================================
    // BORROWER FILE OPERATIONS
    // ==========================================

    // Save borrowers
    public void saveBorrowers(HashMap<Integer, BorrowerDetails> borrowers) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(borrowerFile))) {

            output.writeObject(borrowers);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load borrowers
    @SuppressWarnings("unchecked")
    public HashMap<Integer, BorrowerDetails> loadBorrowers() {

        File file = new File(borrowerFile);

        if (!file.exists()) {
            return new HashMap<Integer, BorrowerDetails>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (HashMap<Integer, BorrowerDetails>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<Integer, BorrowerDetails>();
        }
    }


    // ==========================================
    // LOAN ACCOUNT FILE OPERATIONS
    // ==========================================

    // Save loan accounts
    public void saveLoanAccounts(HashMap<Integer, LoanAccountDetails> loanAccounts) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(loanAccountFile))) {

            output.writeObject(loanAccounts);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load loan accounts
    @SuppressWarnings("unchecked")
    public HashMap<Integer, LoanAccountDetails> loadLoanAccounts() {

        File file = new File(loanAccountFile);

        if (!file.exists()) {
            return new HashMap<Integer, LoanAccountDetails>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (HashMap<Integer, LoanAccountDetails>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<Integer, LoanAccountDetails>();
        }
    }

    // ==========================================
    // PAYMENT FILE OPERATIONS
    // ==========================================

    // Save payments
    public void savePayments(HashMap<Integer, PaymentDetails> payments) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(paymentFile))) {

            output.writeObject(payments);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load payments
    @SuppressWarnings("unchecked")
    public HashMap<Integer, PaymentDetails> loadPayments() {

        File file = new File(paymentFile);

        if (!file.exists()) {
            return new HashMap<Integer, PaymentDetails>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (HashMap<Integer, PaymentDetails>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<Integer, PaymentDetails>();
        }
    }
    
}

