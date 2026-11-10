
package GUI;

import ManagementClasses.*;
import DomainClasses.*;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.util.ArrayList;

public class BorrowerAccountPanel_New extends JPanel {
    
    private ArrayList<BorrowerCard> allBorrowerCards;
    
    // Main sections
    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel borrowerListPanel;
    private JPanel footerPanel;

    // Header components
    private JLabel titleLabel;
    private JTextField searchField;

    // Borrower list components
    private JScrollPane scrollPane;

    // Account count
    private JLabel accountCountLabel;
    private JButton addAccountButton;

    public BorrowerManagement borrowerManagement;
    private BorrowerCard selectedBorrowerCard;

    public BorrowerAccountPanel_New() {

        borrowerManagement = new BorrowerManagement();
        allBorrowerCards = new ArrayList<>();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();
        initializeExistingBorrowers();
        initializeEvents();

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void initializeComponents() {

        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        searchPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        borrowerListPanel = new JPanel();

        borrowerListPanel.setLayout(
            new BoxLayout(borrowerListPanel, BoxLayout.Y_AXIS)
        );

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("Borrower Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText(
            "Search by borrower ID or name"
        );

        accountCountLabel = new JLabel("Total Borrowers: 0");
        addAccountButton = new JButton("+ Add Borrower");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeBorrowerList() {

        scrollPane = new JScrollPane(borrowerListPanel);

        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        borrowerListPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }

    private void initializeExistingBorrowers() {

        HashMap<Integer, BorrowerDetails> allBorrowers =
            borrowerManagement.getAllBorrowers();

        if (allBorrowers == null) {
            return;
        }

        for (BorrowerDetails borrower : allBorrowers.values()) {

            if (borrower == null) {
                continue;
            }

            String borrowerID =
                String.valueOf(borrower.getBorrowerID());

            addBorrowerCard(
                borrowerID,
                borrower.getBorrowerName(),
                borrower.getBorrowerPhoneNo(),
                borrower.getBorrowerEmailAddress(),
                borrower.getBorrowerAddress(),
                borrower.getBorrowerStatus(),
                1
            );
        }
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            JDialog dialog = new JDialog(
                SwingUtilities.getWindowAncestor(this),
                "Add Borrower Account",
                Dialog.ModalityType.APPLICATION_MODAL
            );

            dialog.setSize(700, 600);
            dialog.setLocationRelativeTo(this);

            dialog.add(new AddBorrowerPanel_New(this));
            dialog.setVisible(true);
        });
        
        searchField.getDocument().addDocumentListener(
            new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) {
                    searchBorrower();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    searchBorrower();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    searchBorrower();
                }
            }
        );
    }
    
    private void searchBorrower() {

        String searchText = searchField.getText()
            .trim()
            .toLowerCase();

        borrowerListPanel.removeAll();

        if (searchText.isBlank()) {

            // Display all borrower cards
            for (BorrowerCard card : allBorrowerCards) {
                borrowerListPanel.add(card);
                borrowerListPanel.add(Box.createVerticalStrut(10));
            }

        } else {

            // Display only matching borrower cards
            for (BorrowerCard card : allBorrowerCards) {

                if (card.getBorrowerCardID().trim().toLowerCase().contains(searchText) ||
                    card.getBorrowerCardName().trim().toLowerCase().contains(searchText)) {

                    borrowerListPanel.add(card);
                    borrowerListPanel.add(Box.createVerticalStrut(10));
                }
            }
        }

        borrowerListPanel.revalidate();
        borrowerListPanel.repaint();
    }
    
    public void createAccount_temp(
        String borrowerName_temp,
        int borrowerAge_temp,
        char borrowerGender_temp,
        String borrowerAddress_temp,
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {

        // Validate management object
        if (borrowerManagement == null) {
            throw new IllegalStateException(
                "Borrower management is not initialized."
            );
        }

        // Validate borrower name
        if (borrowerName_temp == null ||
            borrowerName_temp.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Borrower name cannot be empty."
            );
        }

        // Validate age
        if (borrowerAge_temp < 18 || borrowerAge_temp > 120) {
            throw new IllegalArgumentException(
                "Borrower must be between 18 and 120 years old."
            );
        }

        // Validate gender
        if (borrowerGender_temp != 'M' &&
            borrowerGender_temp != 'm' &&
            borrowerGender_temp != 'F' &&
            borrowerGender_temp != 'f') {

            throw new IllegalArgumentException(
                "Invalid borrower gender."
            );
        }

        // Validate address
        if (borrowerAddress_temp == null ||
            borrowerAddress_temp.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Borrower address cannot be empty."
            );
        }

        // Validate phone number
        if (borrowerPhoneNo_temp == null ||
            borrowerPhoneNo_temp.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Borrower phone number cannot be empty."
            );
        }

        if (!borrowerPhoneNo_temp.trim().matches(
            "[0-9+()\\-\\s]+"
        )) {
            throw new IllegalArgumentException(
                "Phone number contains invalid characters."
            );
        }

        String digitsOnly =
            borrowerPhoneNo_temp.trim().replaceAll("\\D", "");

        if (digitsOnly.length() < 7 || digitsOnly.length() > 15) {
            throw new IllegalArgumentException(
                "Phone number must contain 7 to 15 digits."
            );
        }

        // Validate email
        if (borrowerEmailAddress_temp == null ||
            borrowerEmailAddress_temp.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Borrower email address cannot be empty."
            );
        }

        if (!borrowerEmailAddress_temp.trim().matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {
            throw new IllegalArgumentException(
                "Please enter a valid email address."
            );
        }

        // Create borrower account
        int borrowerID_temp = borrowerManagement.createBorrowerAccount(
            borrowerName_temp.trim(),
            borrowerAge_temp,
            Character.toUpperCase(borrowerGender_temp),
            borrowerAddress_temp.trim(),
            borrowerPhoneNo_temp.trim(),
            borrowerEmailAddress_temp.trim()
        );

        // Validate generated ID
        if (borrowerID_temp <= 0) {
            throw new IllegalStateException(
                "A valid borrower ID was not generated."
            );
        }

        // Save borrower data
        borrowerManagement.saveBorrowerFile_temp();

        // Add borrower card after successful creation and saving
        addBorrowerCard(
            String.valueOf(borrowerID_temp),
            borrowerName_temp.trim(),
            borrowerPhoneNo_temp.trim(),
            borrowerEmailAddress_temp.trim(),
            borrowerAddress_temp.trim(),
            borrowerManagement.getBorrowerStatus(borrowerID_temp),
            1
        );
    }

    // Adds a borrower card to the list
    public void addBorrowerCard(
        String borrowerID,
        String fullName,
        String contactNumber,
        String emailAddress,
        String address,
        String status,
        int loanCount) {

        if (borrowerID == null ||
            borrowerID.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Borrower ID cannot be empty."
            );
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Borrower name cannot be empty."
            );
        }

        if (contactNumber == null ||
            contactNumber.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Contact number cannot be empty."
            );
        }

        if (emailAddress == null ||
            emailAddress.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Email address cannot be empty."
            );
        }

        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Address cannot be empty."
            );
        }

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Borrower status cannot be empty."
            );
        }

        if (loanCount < 0) {
            throw new IllegalArgumentException(
                "Loan count cannot be negative."
            );
        }

        BorrowerCard borrowerCard = new BorrowerCard(
            borrowerID,
            fullName,
            contactNumber,
            emailAddress,
            address,
            status,
            loanCount
        );

        borrowerListPanel.add(borrowerCard);
        borrowerListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        borrowerListPanel.revalidate();
        borrowerListPanel.repaint();

        borrowerCard.setSelectionAction(() -> {
            selectBorrowerCard(borrowerCard);
        });
        
        allBorrowerCards.add(borrowerCard);
    }

    // Updates the total number of borrower cards
    private void updateAccountCount() {

        int totalBorrowers = 0;

        for (Component component : borrowerListPanel.getComponents()) {

            if (component instanceof BorrowerCard) {
                totalBorrowers++;
            }   
        }

        accountCountLabel.setText(
            "Total Borrowers: " + totalBorrowers
        );
    }

    public void selectBorrowerCard(BorrowerCard card) {

        if (card == null) {
            return;
        }

        if (selectedBorrowerCard != null) {
            selectedBorrowerCard.setSelected(false);
        }

        selectedBorrowerCard = card;
        selectedBorrowerCard.setSelected(true);
    }
}
