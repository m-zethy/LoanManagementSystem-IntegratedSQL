package GUI;

import ManagementClasses.*;
import DomainClasses.*;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.text.DecimalFormat;

import javax.swing.border.EmptyBorder;
import java.util.ArrayList;

public class ExpandLoanAccount_New extends JPanel {
    
    // Main sections
    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel loanAccountListPanel;
    private JPanel footerPanel;

    // Header components
    private JLabel loanID;
    private JLabel interestRate;
    private JLabel timeAccumulation;
    private JLabel date;
    private JLabel status;
    
    private JLabel futureValue;
    private JLabel principalAmount;
    private JLabel interest;

    // Account count
    private JLabel accountCountLabel;
    
    private LoanAccountDetails loanAccount;
    public BorrowerManagement borrowerManagement;
    private LoanAccountCard selectedLoanAccountCard;
    
    
    
    private PaymentsManagement paymentsManagement;
    private LoanAccountManagement loanAccountManagement;

    private JPanel paymentsContainer;
    private JScrollPane scrollPane;

    private JButton addPaymentButton;

    public ExpandLoanAccount_New(
        PaymentsManagement paymentsManagement_temp,
        LoanAccountManagement loanAccountManagement_temp,
        LoanAccountCard loanAccountCard_temp
    ) {

        paymentsManagement = paymentsManagement_temp;
        loanAccountManagement = loanAccountManagement_temp;
        
        loanAccount = loanAccountManagement.getLoanAccountByID(Integer.parseInt(loanAccountCard_temp.getLoanAccountCardID()));
        
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        initializeComponents();
        initializeHeader();
        initializefooterPanel();
        refreshPayments();
        initilizeEvents();
        
        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
        
    }

    private void initializeComponents() {
        
        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        
        searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));

        loanAccountListPanel = new JPanel();

        loanAccountListPanel.setLayout(
            new BoxLayout(loanAccountListPanel, BoxLayout.Y_AXIS)
        );

        footerPanel = new JPanel(new BorderLayout(10, 10));
        
        loanID = new JLabel("L" + String.valueOf(loanAccount.getLoanAccountID()));
        loanID.setFont(new Font("Arial", Font.BOLD, 22));
        loanID.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        interestRate = new JLabel("Interest Rate: " + (loanAccount.getLoanAccountInterestRate() * 100) + "%");
        interestRate.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        timeAccumulation = new JLabel("Time Accumulation: " + loanAccount.getLoanAccountTimeNumber() + " " + loanAccount.getLoanAccountTimeType());
        timeAccumulation.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        date = new JLabel("Date Started: " + String.valueOf(loanAccount.getLoanAccountDateOfStart()));
        date.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        status = new JLabel("Status: " + loanAccount.getLoanAccountLoanStatus());
        status.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        DecimalFormat formatter = new DecimalFormat("#,##0.00");
        
        futureValue = new JLabel("₱" + formatter.format(loanAccount.getLoanAccountFutureValue()));
        futureValue.setFont(new Font("Arial", Font.BOLD, 22));
        futureValue.setAlignmentX(Component.RIGHT_ALIGNMENT);
                
        principalAmount = new JLabel("Principal Amount: ₱" + formatter.format(loanAccount.getLoanAccountPrincipalAmount()));
        principalAmount.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        interest = new JLabel("Acumulated Interest: ₱" + formatter.format(loanAccount.getLoanAccountInterest()));
        interest.setAlignmentX(Component.RIGHT_ALIGNMENT);

        accountCountLabel = new JLabel("Total Payments: 0");
        addPaymentButton = new JButton("Close Tab");

        paymentsContainer = new JPanel();

        paymentsContainer.setLayout(
            new BoxLayout(paymentsContainer, BoxLayout.Y_AXIS)
        );

        paymentsContainer.setBackground(
            new Color(245, 245, 245)
        );

        scrollPane = new JScrollPane(paymentsContainer);

        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
    }
    
    private void initializeHeader() {

        titlePanel.add(loanID);
        titlePanel.add(interestRate);
        titlePanel.add(timeAccumulation);
        titlePanel.add(date);
        titlePanel.add(status);

        searchPanel.add(futureValue);
        searchPanel.add(principalAmount);
        searchPanel.add(interest);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }
    
    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addPaymentButton, BorderLayout.EAST);
    }
    
    private void initilizeEvents() {
    
        addPaymentButton.addActionListener(e -> {
        
            MainFrame_New.getTabbedPane().remove(this);
        });
    }

    // Refresh payment records
    public void refreshPayments() {

        paymentsContainer.removeAll();

        ArrayList<PaymentDetails> payments =
            paymentsManagement.getAllPayments();

        if (payments.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                "No payment records found."
            );

            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            paymentsContainer.add(Box.createVerticalStrut(20));
            paymentsContainer.add(emptyLabel);

        } else {

            // Display newest payment IDs first
            payments.sort(
                (payment1, payment2) ->
                    Integer.compare(
                        payment2.getPaymentID(),
                        payment1.getPaymentID()
                    )
            );

            for (PaymentDetails payment : payments) {
                
                if (payment.getPaymentLoanAccountID() != loanAccount.getLoanAccountID()) continue;
                
                PaymentCard paymentCard =
                    new PaymentCard(payment);

                paymentCard.setAlignmentX(Component.LEFT_ALIGNMENT);

                paymentCard.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 120)
                );

                paymentsContainer.add(paymentCard);

                paymentsContainer.add(
                    Box.createVerticalStrut(10)
                );
            }
            
            updateAccountCount();
        }

        paymentsContainer.revalidate();
        paymentsContainer.repaint();
    }
    
    private void updateAccountCount() {

        int totalPayments = 0;

        for (Component component : paymentsContainer.getComponents()) {

            if (component instanceof PaymentCard) {
                totalPayments++;
            }   
        }

        accountCountLabel.setText(
            "Total Payments: " + totalPayments
        );
    }
    
}
