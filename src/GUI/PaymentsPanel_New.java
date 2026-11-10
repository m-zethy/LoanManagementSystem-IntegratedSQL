package GUI;

import DomainClasses.PaymentDetails;
import ManagementClasses.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class PaymentsPanel_New extends JPanel {

    private PaymentsManagement paymentsManagement;
    private LoanAccountManagement loanAccountManagement;

    private JPanel paymentsContainer;
    private JScrollPane scrollPane;

    private JButton addPaymentButton;

    public PaymentsPanel_New(
        PaymentsManagement paymentsManagement_temp,
        LoanAccountManagement loanAccountManagement_temp
    ) {

        paymentsManagement = paymentsManagement_temp;
        loanAccountManagement = loanAccountManagement_temp;

        initializeComponents();
        initializeEvents();
        refreshPayments();
    }

    private void initializeComponents() {

        setLayout(new BorderLayout(10, 10));

        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Payments");

        title.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        addPaymentButton = new JButton("Add Payment");

        JPanel headerPanel = new JPanel(new BorderLayout());

        headerPanel.add(title, BorderLayout.WEST);
        headerPanel.add(addPaymentButton, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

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

        add(scrollPane, BorderLayout.CENTER);
    }

    private void initializeEvents() {

        addPaymentButton.addActionListener(e -> {

            openAddPaymentDialog();
        });
    }

    // Open payment form
    private void openAddPaymentDialog() {

        JDialog dialog = new JDialog(
            (Frame) SwingUtilities.getWindowAncestor(this),
            "Add Payment",
            true
        );

        AddPaymentsPanel_New addPaymentPanel =
            new AddPaymentsPanel_New(
                paymentsManagement,
                loanAccountManagement,
                () -> refreshPayments()
            );

        dialog.setContentPane(addPaymentPanel);

        dialog.pack();

        dialog.setMinimumSize(new Dimension(450, 450));

        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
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
        }

        paymentsContainer.revalidate();
        paymentsContainer.repaint();
    }
}