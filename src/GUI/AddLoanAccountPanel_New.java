package GUI;


// IMPORT PACKAGES =========================================================== //
import ManagementClasses.BorrowerManagement;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


// MAIN CLASS ================================================================ //
public class AddLoanAccountPanel_New extends JPanel {
    
    // MAIN VARIBLES ========================================================= //
    private BorrowerManagement borrowerManagement;
    private LoanAccountPanel_New loanAccountPanel;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    private JPanel headerPanel;
    private JPanel loanDetailsPanel;
    private JPanel footerPanel;

    private JPanel borrowerPanel;
    private JPanel principalAmountPanel;
    private JPanel interestTypePanel;
    private JPanel interestRatePanel;
    private JPanel timePanel;
    private JPanel datePanel;
    private JPanel loanStatusPanel;

    private JLabel title;
    private JLabel description;

    private JLabel borrower;
    private JLabel principalAmount;
    private JLabel interestType;
    private JLabel interestRate;
    private JLabel time;
    private JLabel date;
    private JLabel loanStatus;

    private JComboBox<String> cboBorrower;
    private JTextField txtPrincipalAmount;
    private JComboBox<String> cboInterestType;
    private JTextField txtInterestRate;
    private JTextField txtTime;
    private JComboBox<String> cboTimeUnit;
    private JFormattedTextField txtDate;
    private JComboBox<String> cboLoanStatus;

    private JButton createAccount;
    private JButton cancelCreation;
    
    
    // CONSTRUCTOR =========================================================== //
    public AddLoanAccountPanel_New(
        LoanAccountPanel_New loanAccountPanel
    ) {
        
        try {
        
            this.borrowerManagement = new BorrowerManagement();
            this.loanAccountPanel = loanAccountPanel;

            setLayout(new BorderLayout(10, 15));
            setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            initializeComponents();
            initializeHeader();
            initializeLoanDetails();
            initializeFooter();
            initializeEvents();

            add(headerPanel, BorderLayout.NORTH);
            add(loanDetailsPanel, BorderLayout.CENTER);
            add(footerPanel, BorderLayout.SOUTH);
        } catch (SQLException e) {
        
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to retrieve borrower details.", "Data Retrieval Error", JOptionPane.ERROR_MESSAGE);
            
            Window window = SwingUtilities.getWindowAncestor(this);
            if (window != null) window.dispose();
        }
    }

    private void initializeComponents() throws SQLException {

        // Main Panels
        headerPanel = new JPanel();
        loanDetailsPanel = new JPanel();
        footerPanel = new JPanel();

        // Labels
        borrower = new JLabel("Borrower:");
        principalAmount = new JLabel("Principal Amount:");
        interestType = new JLabel("Interest Type:");
        interestRate = new JLabel("Interest Rate:");
        time = new JLabel("Time:");
        date = new JLabel("Date:");
        loanStatus = new JLabel("Loan Status:");

        // Borrower Selection
        cboBorrower = new JComboBox<>();
        cboBorrower.addItem("");

        for (String borrower : borrowerManagement.getLoanAccountAllBorrowerIDAndName()) {
            cboBorrower.addItem(borrower);
        }

        // Principal Amount
        txtPrincipalAmount = new JTextField(25);

        // Interest Type
        cboInterestType = new JComboBox<>(
            new String[]{"", "Simple Interest", "Compound Interest"}
        );

        // Interest Rate
        txtInterestRate = new JTextField(25);

        // Time
        txtTime = new JTextField(10);

        cboTimeUnit = new JComboBox<>(
            new String[]{"", "Months", "Weeks", "Years"}
        );

        // Date
        txtDate = new JFormattedTextField(formatter);

        // Loan Status
        cboLoanStatus = new JComboBox<>(
            new String[]{"", "Pending", "Active", "Completed", "Overdue"}
        );

        // Subsection Panels
        borrowerPanel = createInputRow(borrower, cboBorrower);

        principalAmountPanel = createInputRow(
            principalAmount, txtPrincipalAmount
        );

        interestTypePanel = createInputRow(
            interestType, cboInterestType
        );

        interestRatePanel = createInputRow(
            interestRate, txtInterestRate
        );

        datePanel = createInputRow(date, txtDate);

        loanStatusPanel = createInputRow(
            loanStatus, cboLoanStatus
        );

        // Time Panel
        timePanel = new JPanel(new BorderLayout(10, 5));

        time.setPreferredSize(new Dimension(120, 30));

        JPanel timeInputPanel = new JPanel(
            new GridLayout(1, 2, 10, 0)
        );

        timeInputPanel.add(txtTime);
        timeInputPanel.add(cboTimeUnit);

        timePanel.add(time, BorderLayout.WEST);
        timePanel.add(timeInputPanel, BorderLayout.CENTER);

        timePanel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 55)
        );

        timePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Buttons
        createAccount = new JButton("Create Account");
        cancelCreation = new JButton("Cancel");
    }

    private JPanel createInputRow(
        JLabel label,
        JComponent input
    ) {

        JPanel panel = new JPanel(new BorderLayout(15, 5));

        label.setPreferredSize(new Dimension(200, 30));

        panel.add(label, BorderLayout.WEST);
        panel.add(input, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 55)
        );

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        return panel;
    }

    private void initializeHeader() {

        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        title = new JLabel("New Loan Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        description = new JLabel("Fill in the loan details.");
        description.setFont(new Font("Arial", Font.ITALIC, 15));

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(description);
    }

    private void initializeLoanDetails() {

        loanDetailsPanel.setLayout(
            new BoxLayout(loanDetailsPanel, BoxLayout.Y_AXIS)
        );

        loanDetailsPanel.add(borrowerPanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(principalAmountPanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(interestTypePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(interestRatePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(timePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(datePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(loanStatusPanel);
    }

    private void initializeFooter() {

        footerPanel.setLayout(
            new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );

        footerPanel.add(cancelCreation);
        footerPanel.add(createAccount);
    }

    private void initializeEvents() {

        createAccount.addActionListener(e -> {

            try {

                // Borrower
                String selectedBorrower =
                    String.valueOf(cboBorrower.getSelectedItem());

                if (selectedBorrower.isBlank()) {
                    throw new IllegalArgumentException(
                        "Please select a borrower."
                    );
                }

                // Expected format: ID - Name
                String[] borrowerDetails =
                    selectedBorrower.split("\\s*-\\s*", 2);

                if (borrowerDetails.length != 2) {
                    throw new IllegalArgumentException(
                        "Invalid borrower selection."
                    );
                }

                int borrowerID =
                    Integer.parseInt(borrowerDetails[0].trim());

                String borrowerName =
                    borrowerDetails[1].trim();

                // Principal Amount
                double principalAmount =
                    Double.parseDouble(
                        txtPrincipalAmount.getText().trim()
                    );

                // Interest Type
                String selectedInterestType =
                    String.valueOf(cboInterestType.getSelectedItem());

                if (selectedInterestType.isBlank()) {
                    throw new IllegalArgumentException(
                        "Please select an interest type."
                    );
                }

                // Convert to the format expected by LoanAccountDetails
                String interestType =
                    selectedInterestType.replaceAll("\\s+", "");

                // Interest Rate
                double interestRate =
                    Double.parseDouble(
                        txtInterestRate.getText().trim()
                    );

                // Time
                double time =
                    Double.parseDouble(txtTime.getText().trim());

                String timeType =
                    String.valueOf(cboTimeUnit.getSelectedItem());

                // Date
                LocalDate dateOfStart =
                    LocalDate.parse(
                        txtDate.getText().trim(),
                        formatter
                    );

                // Loan Status
                String loanStatus =
                    String.valueOf(cboLoanStatus.getSelectedItem());

                // Validate selections
                if (timeType.isBlank() || loanStatus.isBlank()) {
                    throw new IllegalArgumentException(
                        "Please complete all selections."
                    );
                }

                // Validate numeric values
                if (!Double.isFinite(principalAmount)
                    || !Double.isFinite(interestRate)
                    || !Double.isFinite(time)
                    || principalAmount <= 0
                    || interestRate < 0
                    || time <= 0) {

                    throw new IllegalArgumentException(
                        "Please enter valid numeric values."
                    );
                }

                // Create Loan Account
                loanAccountPanel.createAccount_temp(
                    borrowerID,
                    borrowerName,
                    principalAmount,
                    interestType,
                    interestRate,
                    time,
                    timeType,
                    dateOfStart,
                    loanStatus
                );

                // Close Dialog
                Window window =
                    SwingUtilities.getWindowAncestor(this);

                if (window != null) {
                    window.dispose();
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );

            } catch (java.time.format.DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid date using MM/dd/yyyy.",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
                );

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        cancelCreation.addActionListener(e -> {

            Window window =
                SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        });
    }
}
