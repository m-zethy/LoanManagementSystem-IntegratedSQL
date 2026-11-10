/*package GUI;

import ManagementClasses.*;
import DomainClasses.*;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.text.DecimalFormat;

public class ExpandedLoanAccount_New extends JPanel{
    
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

    // Borrower list components
    private JScrollPane scrollPane;

    // Account count
    private JLabel accountCountLabel;
    private JButton addAccountButton;
    
    private LoanAccountDetails loanAccount;
    public BorrowerManagement borrowerManagement;
    public LoanAccountManagement loanAccountManagement;
    private LoanAccountCard selectedLoanAccountCard;

    public ExpandedLoanAccount_New(LoanAccountCard card) {
        
        borrowerManagement = new BorrowerManagement();
        loanAccountManagement = new LoanAccountManagement();
        
        loanAccount = loanAccountManagement.getLoanAccountByID(Integer.parseInt(card.getLoanAccountCardID()));

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();
        initializeExistingLoans();
        initializeEvents();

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
        
        loanID = new JLabel(String.valueOf(loanAccount.getLoanAccountID()));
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

        accountCountLabel = new JLabel("Total Loans: 0");
        addAccountButton = new JButton("Close Tab");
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

    private void initializeBorrowerList() {

        scrollPane = new JScrollPane(loanAccountListPanel);

        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        loanAccountListPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }

    private void initializeExistingLoans() {

        HashMap<Integer, LoanAccountDetails> allLoanAccounts =
            loanAccountManagement.getAllLoanAccounts();

        if (allLoanAccounts == null) {
            return;
        }

        for (LoanAccountDetails loanAccount : allLoanAccounts.values()) {

            if (loanAccount == null) {
                continue;
            }
            
            if (loanAccount.getLoanAccountBorrowerID() == borrower.getBorrowerID()) {
                
                String loanAccountID = String.valueOf(loanAccount.getLoanAccountID());
                
                addLoanAccountCard(
                    "L" + loanAccountID,
                    loanAccount.getLoanAccountPrincipalAmount(),
                    String.valueOf(loanAccount.getLoanAccountDateOfStart()),
                    String.valueOf(loanAccount.getLoanAccountBorrowerID()),
                    loanAccount.getLoanAccountLoanStatus(),
                    loanAccount.getLoanAccountFutureValue()
                );
            }
        }
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            MainFrame_New.getTabbedPane().remove(this);
        });
    }
    
    
    public void addLoanAccountCard(
        String loanAccountID,
        double principalAmount,
        String date,
        String borrowerID,
        String status,
        double futureValue
    ) {

        LoanAccountCard loanAccountCard = new LoanAccountCard(
            loanAccountID,
            principalAmount,
            date,
            Integer.parseInt(borrowerID),
            status,
            futureValue
        );

        loanAccountListPanel.add(loanAccountCard);
        loanAccountListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        loanAccountListPanel.revalidate();
        loanAccountListPanel.repaint();

        loanAccountCard.setSelectionAction(() -> {
            selectLoanAccountCard(loanAccountCard);
        });
        
    }

    // Updates the total number of borrower cards
    private void updateAccountCount() {

        int totalLoans = 0;

        for (Component component : loanAccountListPanel.getComponents()) {

            if (component instanceof LoanAccountCard) {
                totalLoans++;
            }   
        }

        accountCountLabel.setText(
            "Total Loans: " + totalLoans
        );
    }

    public void selectLoanAccountCard(LoanAccountCard card) {

        if (card == null) {
            return;
        }

        if (selectedLoanAccountCard != null) {
            selectedLoanAccountCard.setSelected(false);
        }

        selectedLoanAccountCard = card;
        selectedLoanAccountCard.setSelected(true);
    }
    
}*/
