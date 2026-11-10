package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BorrowerCard extends JPanel {

    // Borrower information
    private String borrowerID;
    private String fullName;
    private String contactNumber;
    private String emailAddress;
    private String address;
    private String status;
    private int loanCount;

    // Card sections
    private JPanel informationPanel;
    private JPanel actionPanel;

    // Information components
    private JLabel nameLabel;
    private JLabel idLabel;
    private JLabel contactLabel;
    private JLabel loanCountLabel;
    private JLabel statusLabel;

    // Action buttons
    private JButton expandButton;

    private boolean selected = false;
    private Runnable selectionAction;

    // Constructor 
    public BorrowerCard(
        String borrowerID,
        String fullName,
        String contactNumber,
        String emailAddress,
        String address,
        String status,
        int loanCount
    ) {

        validateBorrowerInformation(
            borrowerID,
            fullName,
            contactNumber,
            emailAddress,
            address,
            status,
            loanCount
        );

        this.borrowerID = borrowerID.trim();
        this.fullName = fullName.trim();
        this.contactNumber = contactNumber.trim();
        this.emailAddress = emailAddress.trim();
        this.address = address.trim();
        this.status = status.trim();
        this.loanCount = loanCount;

        setLayout(new BorderLayout(10, 10));

        setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
            )
        );

        setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 110)
        );

        initializeComponents();
        initializeInformation();
        initializeActions();
        initializeEvents();

        add(informationPanel, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.EAST);

        // Actions are initially hidden
        actionPanel.setVisible(false);

        // Make the card selectable
        addSelectionListener(this);
    }

    // Validates borrower information before constructing the card
    private void validateBorrowerInformation(
        String borrowerID,
        String fullName,
        String contactNumber,
        String emailAddress,
        String address,
        String status,
        int loanCount
    ) {

        if (borrowerID == null ||
            borrowerID.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Borrower ID cannot be empty."
            );
        }

        try {

            if (Integer.parseInt(borrowerID.trim()) <= 0) {
                throw new IllegalArgumentException(
                    "Borrower ID must be greater than zero."
                );
            }

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                "Borrower ID must be a valid whole number."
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

        if (!contactNumber.trim().matches(
            "[0-9+()\\-\\s]+"
        )) {
            throw new IllegalArgumentException(
                "Contact number contains invalid characters."
            );
        }

        String digitsOnly =
            contactNumber.trim().replaceAll("\\D", "");

        if (digitsOnly.length() < 7 ||
            digitsOnly.length() > 15) {

            throw new IllegalArgumentException(
                "Contact number must contain 7 to 15 digits."
            );
        }

        if (emailAddress == null ||
            emailAddress.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Email address cannot be empty."
            );
        }

        if (!emailAddress.trim().matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {
            throw new IllegalArgumentException(
                "Invalid email address."
            );
        }

        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Borrower address cannot be empty."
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
    }

    private void initializeComponents() {

        informationPanel = new JPanel();
        informationPanel.setLayout(
            new BoxLayout(informationPanel, BoxLayout.Y_AXIS)
        );

        actionPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        nameLabel = new JLabel(fullName);
        nameLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        idLabel = new JLabel("ID: " + borrowerID);

        contactLabel = new JLabel(
            "Contact: " + contactNumber
        );

        loanCountLabel = new JLabel(
            "Loan Accounts: " + loanCount
        );

        statusLabel = new JLabel(
            "Status: " + status
        );

        expandButton = new JButton("Expand");
    }

    private void initializeInformation() {

        informationPanel.add(nameLabel);
        informationPanel.add(Box.createVerticalStrut(5));

        informationPanel.add(idLabel);
        informationPanel.add(contactLabel);

        informationPanel.add(loanCountLabel);
        informationPanel.add(statusLabel);
    }

    private void initializeActions() {

        actionPanel.add(expandButton);
    }
    
    private void initializeEvents() {
    
        expandButton.addActionListener(e -> {
            
            ExpandBorrower_New expandedPanel = new ExpandBorrower_New(this);
            
            MainFrame_New.getTabbedPane().addTab(this.getBorrowerCardName() + " - B" + this.getBorrowerCardID(), expandedPanel);
            MainFrame_New.getTabbedPane().setSelectedComponent(expandedPanel);
        });
    }

    // Select or deselect this borrower card
    private void toggleSelection() {

        setSelected(!selected);
    }

    // Attach selection behavior to the card and its children
    private void addSelectionListener(Component component) {

        if (component instanceof JButton) {
            return;
        }

        component.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (selectionAction != null) {
                    selectionAction.run();
                }
            }
        });

        if (component instanceof Container) {

            for (Component child :
                ((Container) component).getComponents()) {

                addSelectionListener(child);
            }
        }
    }

    public void setSelectionAction(Runnable action) {
        this.selectionAction = action;
    }

    public void setSelected(boolean selected) {

        this.selected = selected;

        actionPanel.setVisible(selected);

        if (selected) {

            setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(50, 120, 220), 2
                    ),
                    BorderFactory.createEmptyBorder(11, 14, 11, 14)
                )
            );

        } else {

            setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(12, 15, 12, 15)
                )
            );
        }

        revalidate();
        repaint();
    }
    
    public String getBorrowerCardID() {
        return borrowerID;
    }
    
    public String getBorrowerCardName() {
        return fullName;
    }
}
