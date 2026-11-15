package GUI;

import DomainClasses.*;
import ManagementClasses.*;

import java.awt.*;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class DashboardPanel_New extends JPanel {

    private BorrowerManagement borrowerManagement;
    private LoanAccountManagement loanAccountManagement;
    private PaymentsManagement paymentsManagement;

    private JPanel statisticsPanel;
    private JPanel recentPaymentsPanel;

    private JLabel lblDate;

    private DecimalFormat currencyFormat =
        new DecimalFormat("₱#,##0.00");

    public DashboardPanel_New(
        BorrowerManagement borrowerManagement_temp,
        LoanAccountManagement loanAccountManagement_temp,
        PaymentsManagement paymentsManagement_temp
    ) {

        try {
        
            borrowerManagement = borrowerManagement_temp;
            loanAccountManagement = loanAccountManagement_temp;
            paymentsManagement = paymentsManagement_temp;

            initializeComponents();
            refreshDashboard();
        } catch (SQLException e) {
        
            e.printStackTrace();
        }
    }

    // ==========================================
    // INITIALIZE COMPONENTS
    // ==========================================

    private void initializeComponents() throws SQLException{

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));

        setBorder(new EmptyBorder(25, 25, 25, 25));

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(
            new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );
        titlePanel.setOpaque(false);

        JLabel lblTitle = new JLabel("Dashboard");

        lblTitle.setFont(
            new Font("Arial", Font.BOLD, 28)
        );

        JLabel lblSubtitle = new JLabel(
            "Overview of your lending management system"
        );

        lblSubtitle.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        lblSubtitle.setForeground(Color.GRAY);

        titlePanel.add(lblTitle);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(lblSubtitle);

        lblDate = new JLabel();

        lblDate.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(lblDate, BorderLayout.EAST);

        // STATISTICS
        statisticsPanel = new JPanel(
            new GridLayout(2, 3, 15, 15)
        );

        statisticsPanel.setOpaque(false);

        // RECENT PAYMENTS
        recentPaymentsPanel = new JPanel();

        recentPaymentsPanel.setLayout(
            new BoxLayout(
                recentPaymentsPanel,
                BoxLayout.Y_AXIS
            )
        );

        recentPaymentsPanel.setBackground(Color.WHITE);

        JScrollPane recentPaymentsScroll =
            new JScrollPane(recentPaymentsPanel);

        recentPaymentsScroll.setBorder(
            new LineBorder(new Color(225, 225, 225))
        );

        recentPaymentsScroll.setPreferredSize(
            new Dimension(300, 300)
        );

        // RECENT PAYMENTS CONTAINER
        JPanel recentSection = new JPanel(new BorderLayout(0, 10));

        recentSection.setOpaque(false);

        JLabel lblRecentTitle = new JLabel(
            "Recent Payment Transactions"
        );

        lblRecentTitle.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        recentSection.add(lblRecentTitle, BorderLayout.NORTH);
        recentSection.add(recentPaymentsScroll, BorderLayout.CENTER);

        // REFRESH BUTTON
        JButton btnRefresh = new JButton("Refresh Dashboard");

        btnRefresh.addActionListener(e -> {
            try {
                refreshDashboard();
            } catch (SQLException ex) {
                System.getLogger(DashboardPanel_New.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        bottomPanel.setOpaque(false);
        bottomPanel.add(btnRefresh);

        // MAIN CONTENT
        JPanel contentPanel = new JPanel(new BorderLayout(0, 25));

        contentPanel.setOpaque(false);

        contentPanel.add(statisticsPanel, BorderLayout.NORTH);
        contentPanel.add(recentSection, BorderLayout.CENTER);
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    // ==========================================
    // REFRESH DASHBOARD
    // ==========================================

    public void refreshDashboard() throws SQLException {

        lblDate.setText(
            "Today: " + LocalDate.now()
        );

        refreshStatistics();
        refreshRecentPayments();
    }

    // ==========================================
    // STATISTICS
    // ==========================================

    private void refreshStatistics() throws SQLException {

        statisticsPanel.removeAll();

        HashMap<Integer, BorrowerDetails> borrowers =
            borrowerManagement.getAllBorrowers();

        HashMap<Integer, LoanAccountDetails> loans =
            loanAccountManagement.getAllLoanAccounts();

        int totalBorrowers = borrowers.size();

        int totalLoans = loans.size();

        int activeLoans = 0;

        int completedLoans = 0;

        double totalPrincipal = 0.0;

        double totalFutureValue = 0.0;

        for (LoanAccountDetails loan : loans.values()) {

            if (loan.getLoanAccountLoanStatus()
                    .equalsIgnoreCase("Active")) {

                activeLoans++;

            } else if (loan.getLoanAccountLoanStatus()
                    .equalsIgnoreCase("Completed")) {

                completedLoans++;
            }

            totalPrincipal +=
                loan.getLoanAccountPrincipalAmount();

            totalFutureValue +=
                loan.getLoanAccountFutureValue();
        }

        double totalPayments =
            paymentsManagement.getTotalPayments();

        double outstandingBalance =
            Math.max(0.0, totalFutureValue - totalPayments);

        // CREATE STATISTIC CARDS

        statisticsPanel.add(
            createStatisticCard(
                "Total Borrowers",
                String.valueOf(totalBorrowers),
                "Registered borrower accounts",
                new Color(52, 152, 219)
            )
        );

        statisticsPanel.add(
            createStatisticCard(
                "Total Loan Accounts",
                String.valueOf(totalLoans),
                "All registered loan accounts",
                new Color(142, 68, 173)
            )
        );

        statisticsPanel.add(
            createStatisticCard(
                "Active Loans",
                String.valueOf(activeLoans),
                "Currently active accounts",
                new Color(39, 174, 96)
            )
        );

        statisticsPanel.add(
            createStatisticCard(
                "Completed Loans",
                String.valueOf(completedLoans),
                "Fully completed accounts",
                new Color(22, 160, 133)
            )
        );

        statisticsPanel.add(
            createStatisticCard(
                "Total Principal Released",
                currencyFormat.format(totalPrincipal),
                "Combined original loan amounts",
                new Color(230, 126, 34)
            )
        );

        statisticsPanel.add(
            createStatisticCard(
                "Payments Collected",
                currencyFormat.format(totalPayments),
                "Total recorded payments",
                new Color(41, 128, 185)
            )
        );

        statisticsPanel.add(
            createStatisticCard(
                "Outstanding Balance",
                currencyFormat.format(outstandingBalance),
                "Remaining amount to collect",
                new Color(192, 57, 43)
            )
        );

        statisticsPanel.revalidate();
        statisticsPanel.repaint();
    }

    // ==========================================
    // STATISTIC CARD DESIGN
    // ==========================================

    private JPanel createStatisticCard(
        String title,
        String value,
        String description,
        Color accentColor
    ) {

        JPanel card = new JPanel(new BorderLayout(0, 10));

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(new Color(225, 225, 225)),
                new EmptyBorder(18, 18, 18, 18)
            )
        );

        JLabel lblTitle = new JLabel(title);

        lblTitle.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        lblTitle.setForeground(Color.GRAY);

        JLabel lblValue = new JLabel(value);

        lblValue.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        lblValue.setForeground(accentColor);

        JLabel lblDescription = new JLabel(description);

        lblDescription.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        lblDescription.setForeground(Color.GRAY);

        JPanel textPanel = new JPanel();

        textPanel.setLayout(
            new BoxLayout(textPanel, BoxLayout.Y_AXIS)
        );

        textPanel.setOpaque(false);

        textPanel.add(lblTitle);
        textPanel.add(Box.createVerticalStrut(12));
        textPanel.add(lblValue);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(lblDescription);

        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    // ==========================================
    // RECENT PAYMENT TRANSACTIONS
    // ==========================================

    private void refreshRecentPayments() {

        recentPaymentsPanel.removeAll();

        ArrayList<PaymentDetails> payments =
            paymentsManagement.getAllPayments();

        // Sort newest payment IDs first
        payments.sort(
            Comparator.comparingInt(
                PaymentDetails::getPaymentID
            ).reversed()
        );

        if (payments.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                "No payment transactions recorded yet."
            );

            emptyLabel.setBorder(
                new EmptyBorder(20, 15, 20, 15)
            );

            recentPaymentsPanel.add(emptyLabel);

        } else {

            int displayedPayments = Math.min(
                payments.size(), 5
            );

            for (int i = 0; i < displayedPayments; i++) {

                PaymentDetails payment = payments.get(i);

                recentPaymentsPanel.add(
                    createRecentPaymentItem(payment)
                );

                recentPaymentsPanel.add(
                    new JSeparator()
                );
            }
        }

        recentPaymentsPanel.revalidate();
        recentPaymentsPanel.repaint();
    }

    // ==========================================
    // RECENT PAYMENT ITEM
    // ==========================================

    private JPanel createRecentPaymentItem(
        PaymentDetails payment
    ) {

        JPanel item = new JPanel(new BorderLayout(10, 5));

        item.setBackground(Color.WHITE);

        item.setBorder(
            new EmptyBorder(12, 15, 12, 15)
        );

        JPanel detailsPanel = new JPanel();

        detailsPanel.setLayout(
            new BoxLayout(detailsPanel, BoxLayout.Y_AXIS)
        );

        detailsPanel.setOpaque(false);

        JLabel lblBorrower = new JLabel(
            payment.getPaymentBorrowerName()
        );

        lblBorrower.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JLabel lblDetails = new JLabel(
            "Payment ID: " + payment.getPaymentID()
            + " | Loan ID: " + payment.getPaymentLoanAccountID()
        );

        lblDetails.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        lblDetails.setForeground(Color.GRAY);

        JLabel lblDate = new JLabel(
            String.valueOf(payment.getPaymentDate())
        );

        lblDate.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        lblDate.setForeground(Color.GRAY);

        detailsPanel.add(lblBorrower);
        detailsPanel.add(Box.createVerticalStrut(5));
        detailsPanel.add(lblDetails);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(lblDate);

        JLabel lblAmount = new JLabel(
            currencyFormat.format(payment.getPaymentAmount())
        );

        lblAmount.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        lblAmount.setForeground(
            new Color(39, 174, 96)
        );

        item.add(detailsPanel, BorderLayout.CENTER);
        item.add(lblAmount, BorderLayout.EAST);

        return item;
    }
}
