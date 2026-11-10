package GUI;

import DomainClasses.LoanAccountDetails;
import ManagementClasses.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class AddPaymentsPanel_New extends JPanel {

    private PaymentsManagement paymentsManagement;
    private LoanAccountManagement loanAccountManagement;

    private JComboBox<LoanAccountDetails> loanAccountDropdown;

    private JTextField paymentAmountField;
    private JComboBox<String> paymentMethodDropdown;

    private JLabel borrowerLabel;
    private JLabel outstandingBalanceLabel;

    private JButton saveButton;

    private Runnable refreshCallback;

    public AddPaymentsPanel_New(
        PaymentsManagement paymentsManagement_temp,
        LoanAccountManagement loanAccountManagement_temp,
        Runnable refreshCallback_temp
    ) {

        paymentsManagement = paymentsManagement_temp;
        loanAccountManagement = loanAccountManagement_temp;
        refreshCallback = refreshCallback_temp;

        initializeComponents();
        initializeEvents();
        loadActiveLoanAccounts();
    }

    private void initializeComponents() {

        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel formPanel = new JPanel(
            new GridLayout(0, 1, 5, 8)
        );

        JLabel title = new JLabel("Record Payment");

        title.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        loanAccountDropdown = new JComboBox<>();

        borrowerLabel = new JLabel("Borrower: -");

        outstandingBalanceLabel =
            new JLabel("Outstanding Balance: -");

        paymentAmountField = new JTextField();

        paymentMethodDropdown = new JComboBox<>(
            new String[] {
                "Cash",
                "Bank Transfer",
                "GCash",
                "Maya",
                "Other"
            }
        );

        saveButton = new JButton("Save Payment");

        formPanel.add(title);

        formPanel.add(new JLabel("Select Loan Account"));
        formPanel.add(loanAccountDropdown);

        formPanel.add(borrowerLabel);

        formPanel.add(outstandingBalanceLabel);

        formPanel.add(new JLabel("Payment Amount"));
        formPanel.add(paymentAmountField);

        formPanel.add(new JLabel("Payment Method"));
        formPanel.add(paymentMethodDropdown);

        formPanel.add(saveButton);

        add(formPanel, BorderLayout.NORTH);

        // Display loan account information in the dropdown
        loanAccountDropdown.setRenderer(
            new DefaultListCellRenderer() {

                @Override
                public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus
                ) {

                    super.getListCellRendererComponent(
                        list,
                        value,
                        index,
                        isSelected,
                        cellHasFocus
                    );

                    if (value instanceof LoanAccountDetails) {

                        LoanAccountDetails loan =
                            (LoanAccountDetails) value;

                        DecimalFormat formatter =
                            new DecimalFormat("#,##0.00");

                        setText(
                            loan.getLoanAccountID()
                            + " - "
                            + loan.getLoanAccountBorrowerName()
                            + " - ₱"
                            + formatter.format(
                                loan.getLoanAccountPrincipalAmount()
                            )
                        );
                    }

                    return this;
                }
            }
        );
    }

    private void initializeEvents() {

        loanAccountDropdown.addActionListener(e -> {
            updateSelectedLoanInformation();
        });

        saveButton.addActionListener(e -> {
            savePayment();
        });
    }

    // Load only active loan accounts
    public void loadActiveLoanAccounts() {

        loanAccountDropdown.removeAllItems();

        ArrayList<LoanAccountDetails> loanAccounts =
            new ArrayList<>(
                loanAccountManagement.getAllLoanAccounts().values()
            );

        for (LoanAccountDetails loan : loanAccounts) {

            if (loan.getLoanAccountLoanStatus()
                    .equalsIgnoreCase("Active")) {

                double outstanding =
                    paymentsManagement.getOutstandingBalance(
                        loan.getLoanAccountID()
                    );

                if (outstanding > 0) {
                    loanAccountDropdown.addItem(loan);
                }
            }
        }

        updateSelectedLoanInformation();
    }

    // Update selected loan information
    private void updateSelectedLoanInformation() {

        LoanAccountDetails selectedLoan =
            (LoanAccountDetails) loanAccountDropdown.getSelectedItem();

        if (selectedLoan == null) {

            borrowerLabel.setText("Borrower: -");

            outstandingBalanceLabel.setText(
                "Outstanding Balance: -"
            );

            return;
        }

        double outstanding =
            paymentsManagement.getOutstandingBalance(
                selectedLoan.getLoanAccountID()
            );

        DecimalFormat formatter = new DecimalFormat("#,##0.00");

        borrowerLabel.setText(
            "Borrower: "
            + selectedLoan.getLoanAccountBorrowerName()
        );

        outstandingBalanceLabel.setText(
            "Outstanding Balance: ₱"
            + formatter.format(outstanding)
        );
    }

    // Save payment
    private void savePayment() {

        LoanAccountDetails selectedLoan =
            (LoanAccountDetails) loanAccountDropdown.getSelectedItem();

        if (selectedLoan == null) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a loan account.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            double paymentAmount = Double.parseDouble(
                paymentAmountField.getText().trim()
            );

            String paymentMethod =
                (String) paymentMethodDropdown.getSelectedItem();

            int paymentID = paymentsManagement.createPayment(
                selectedLoan.getLoanAccountID(),
                paymentAmount,
                paymentMethod
            );

            paymentsManagement.savePaymentFile_temp();

            JOptionPane.showMessageDialog(
                this,
                "Payment successfully recorded!\nPayment ID: "
                + paymentID,
                "Payment Successful",
                JOptionPane.INFORMATION_MESSAGE
            );

            paymentAmountField.setText("");

            loadActiveLoanAccounts();

            if (refreshCallback != null) {
                refreshCallback.run();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid payment amount.",
                "Invalid Amount",
                JOptionPane.WARNING_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Payment Error",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }
}