package GUI;

import ManagementClasses.*;

import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.swing.*;
import java.sql.SQLException;

public class LoanAccountCard extends JPanel {

    // Loan account information
    private int loanAccountID;
    private BigDecimal principalAmount;
    private LocalDateTime date;
    private int borrowerID;
    private String status;
    private BigDecimal futureValue;

    // Card sections
    private JPanel informationPanel;
    private JPanel actionPanel;

    // Information components
    private JLabel idLabel;
    private JLabel PALabel;
    private JLabel dateLabel;
    private JLabel borrowerIDLabel;
    private JLabel statusLabel;
    private JLabel FVLabel;

    // Action buttons
    private JButton expandButton;

    private boolean selected = false;
    private Runnable selectionAction;

    public LoanAccountCard(
        int loanAccountID,
        BigDecimal principalAmount,
        LocalDateTime date,
        int borrowerID,
        String status,
        BigDecimal futureValue
    ) throws SQLException {

        this.loanAccountID = loanAccountID;
        this.principalAmount = principalAmount;
        this.date = date;
        this.borrowerID = borrowerID;
        this.status = status;
        this.futureValue = futureValue;

        setLayout(new BorderLayout(10, 10));

        setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
            )
        );

        setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 150)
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

    private void initializeComponents() {

        informationPanel = new JPanel();

        informationPanel.setLayout(
            new BoxLayout(informationPanel, BoxLayout.Y_AXIS)
        );

        actionPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        idLabel = new JLabel("L" + loanAccountID);
        idLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        PALabel = new JLabel(
            "Principal Amount: " + principalAmount
        );

        dateLabel = new JLabel(
            "Date Started: " + date
        );

        borrowerIDLabel = new JLabel(
            "Borrower ID: B" + borrowerID
        );

        statusLabel = new JLabel(
            "Status: " + status
        );

        FVLabel = new JLabel(
            "Future Value: " + futureValue
        );

        expandButton = new JButton("Expand");
    }

    private void initializeInformation() {

        informationPanel.add(idLabel);
        informationPanel.add(Box.createVerticalStrut(5));

        informationPanel.add(PALabel);
        informationPanel.add(dateLabel);
        informationPanel.add(borrowerIDLabel);
        informationPanel.add(statusLabel);
        informationPanel.add(FVLabel);
    }

    private void initializeActions() {

        actionPanel.add(expandButton);
    }
    
    private void initializeEvents() throws SQLException {
    
        expandButton.addActionListener(e -> {
            
            ExpandLoanAccount_New_New expandedPanel = null;
            try {
                expandedPanel = new ExpandLoanAccount_New_New(this);
            } catch (SQLException ex) {
                System.getLogger(LoanAccountCard.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
            MainFrame_New.getTabbedPane().addTab("L" + this.getLoanAccountCardID(), expandedPanel);
            MainFrame_New.getTabbedPane().setSelectedComponent(expandedPanel);
        });
    }

    // Attach selection behavior to the card and its children
    private void addSelectionListener(Component component) {

        // Do not attach selection listeners to buttons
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

    // Assign selection behavior from the parent panel
    public void setSelectionAction(Runnable action) {
        this.selectionAction = action;
    }

    // Select or deselect this card
    public void setSelected(boolean selected) {

        this.selected = selected;

        actionPanel.setVisible(selected);

        if (selected) {

            setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(50, 120, 220), 2
                    ),
                    BorderFactory.createEmptyBorder(
                        11, 14, 11, 14
                    )
                )
            );

        } else {

            setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        Color.LIGHT_GRAY
                    ),
                    BorderFactory.createEmptyBorder(
                        12, 15, 12, 15
                    )
                )
            );
        }

        revalidate();
        repaint();
    }
    
    public int getLoanAccountCardID() {
        return loanAccountID;
    }
    
    public String getLoanAccountCardBorrowerID() {
        return String.valueOf(borrowerID);
    }
}
