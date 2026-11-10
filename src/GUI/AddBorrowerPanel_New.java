
package GUI;

import ManagementClasses.*;

import java.awt.*;
import javax.swing.*;

public class AddBorrowerPanel_New extends JPanel {

    private BorrowerAccountPanel_New borrowerAccountPanel;

    // Main Sections
    private JPanel headerPanel;
    private JPanel borrowerDetailsPanel;
    private JPanel footerPanel;

    // Subsections
    private JPanel borrowerName;
    private JPanel borrowerAge;
    private JPanel borrowerGender;
    private JPanel borrowerAddress;
    private JPanel borrowerPhoneNo;
    private JPanel borrowerEmailAddress;

    // Title labels
    private JLabel title;
    private JLabel description;

    // Labels
    private JLabel name;
    private JLabel age;
    private JLabel gender;
    private JLabel address;
    private JLabel phoneNo;
    private JLabel emailAddress;

    // Input components
    private JTextField txtName;
    private JTextField txtAge;
    private JRadioButton radBtnMale;
    private JRadioButton radBtnFemale;
    private JTextArea txtAddress;
    private JTextField txtPhoneNo;
    private JTextField txtEmailAddress;

    // Radio Button Group
    private ButtonGroup radioGroup;

    // Buttons
    private JButton createAccount;
    private JButton cancelCreation;

    public AddBorrowerPanel_New(
        BorrowerAccountPanel_New borrowerAccountPanel) {

        if (borrowerAccountPanel == null) {
            throw new IllegalArgumentException(
                "Borrower account panel cannot be null."
            );
        }

        this.borrowerAccountPanel = borrowerAccountPanel;

        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerDetails();
        initializeFooter();
        initializeEvents();

        add(headerPanel, BorderLayout.NORTH);
        add(borrowerDetailsPanel, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void initializeComponents() {

        headerPanel = new JPanel();
        borrowerDetailsPanel = new JPanel();
        footerPanel = new JPanel();

        name = new JLabel("Full Name:");
        age = new JLabel("Age:");
        gender = new JLabel("Gender:");
        address = new JLabel("Home Address:");
        phoneNo = new JLabel("Phone Number:");
        emailAddress = new JLabel("Email Address:");

        txtName = new JTextField(25);
        txtAge = new JTextField(15);
        txtAddress = new JTextArea(3, 25);
        txtPhoneNo = new JTextField(15);
        txtEmailAddress = new JTextField(25);

        radBtnMale = new JRadioButton("Male");
        radBtnFemale = new JRadioButton("Female");

        radioGroup = new ButtonGroup();
        radioGroup.add(radBtnMale);
        radioGroup.add(radBtnFemale);

        createAccount = new JButton("Create Account");
        cancelCreation = new JButton("Cancel");

        title = new JLabel("New Borrower Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        description = new JLabel(
            "Fill in the borrower's details."
        );
        description.setFont(new Font("Arial", Font.ITALIC, 15));

        borrowerName = createInputRow(name, txtName);
        borrowerAge = createInputRow(age, txtAge);

        borrowerAddress = createInputRow(
            address, new JScrollPane(txtAddress)
        );

        borrowerPhoneNo = createInputRow(phoneNo, txtPhoneNo);

        borrowerEmailAddress = createInputRow(
            emailAddress, txtEmailAddress
        );

        borrowerGender = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        borrowerGender.add(gender);
        borrowerGender.add(radBtnMale);
        borrowerGender.add(radBtnFemale);
    }

    private JPanel createInputRow(
        JLabel label, JComponent input) {

        JPanel panel = new JPanel(new BorderLayout(15, 5));

        label.setPreferredSize(new Dimension(120, 30));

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

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(description);
    }

    private void initializeBorrowerDetails() {

        borrowerDetailsPanel.setLayout(
            new BoxLayout(borrowerDetailsPanel, BoxLayout.Y_AXIS)
        );

        borrowerDetailsPanel.add(borrowerName);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerAge);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerGender.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        borrowerGender.setAlignmentX(Component.LEFT_ALIGNMENT);

        borrowerDetailsPanel.add(borrowerGender);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerAddress);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerPhoneNo);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerEmailAddress);
    }

    private void initializeFooter() {

        footerPanel.setLayout(
            new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );

        footerPanel.add(cancelCreation);
        footerPanel.add(createAccount);
    }

    public void initializeEvents() {

        createAccount.addActionListener(e -> createBorrower());

        cancelCreation.addActionListener(e -> closeDialog());
    }

    // Validates input and creates the borrower account
    private void createBorrower() {

        try {

            String name = txtName.getText().trim();
            String age = txtAge.getText().trim();
            String address = txtAddress.getText().trim();
            String phoneNo = txtPhoneNo.getText().trim();
            String emailAddress = txtEmailAddress.getText().trim();

            // Check required fields
            if (name.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter the borrower's full name."
                );
            }

            if (age.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter the borrower's age."
                );
            }

            if (!radBtnMale.isSelected() &&
                !radBtnFemale.isSelected()) {

                throw new IllegalArgumentException(
                    "Please select the borrower's gender."
                );
            }

            if (address.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter the borrower's home address."
                );
            }

            if (phoneNo.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter the borrower's phone number."
                );
            }

            if (emailAddress.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter the borrower's email address."
                );
            }

            // Validate age format
            int newAge;

            try {
                newAge = Integer.parseInt(age);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException(
                    "Age must be a valid whole number."
                );
            }

            // Validate age range
            if (newAge < 18 || newAge > 120) {
                throw new IllegalArgumentException(
                    "Borrower must be between 18 and 120 years old."
                );
            }

            // Determine gender
            char gender;

            if (radBtnMale.isSelected()) {
                gender = 'M';
            } else {
                gender = 'F';
            }

            // Validate phone number
            if (!phoneNo.matches("[0-9+()\\-\\s]+")) {
                throw new IllegalArgumentException(
                    "Phone number contains invalid characters."
                );
            }

            String digitsOnly = phoneNo.replaceAll("\\D", "");

            if (digitsOnly.length() < 7 ||
                digitsOnly.length() > 15) {

                throw new IllegalArgumentException(
                    "Phone number must contain 7 to 15 digits."
                );
            }

            // Validate email
            if (!emailAddress.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            )) {
                throw new IllegalArgumentException(
                    "Please enter a valid email address."
                );
            }

            // Create account
            borrowerAccountPanel.createAccount_temp(
                name,
                newAge,
                gender,
                address,
                phoneNo,
                emailAddress
            );

            closeDialog();

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Invalid Borrower Information",
                JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "An error occurred while creating the borrower account:\n"
                    + ex.getMessage(),
                "Account Creation Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void closeDialog() {

        Window window = SwingUtilities.getWindowAncestor(this);

        if (window != null) {
            window.dispose();
        }
    }
}
