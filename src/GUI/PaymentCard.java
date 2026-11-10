package GUI;

import DomainClasses.PaymentDetails;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.text.DecimalFormat;

public class PaymentCard extends JPanel {

    private PaymentDetails payment;

    public PaymentCard(PaymentDetails payment_temp) {

        payment = payment_temp;

        initializeComponents();
    }

    private void initializeComponents() {

        setLayout(new BorderLayout(10, 5));
        setBackground(Color.WHITE);

        setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(12, 15, 12, 15)
        ));

        DecimalFormat formatter = new DecimalFormat("#,##0.00");

        JLabel paymentTitle = new JLabel(
            payment.getPaymentTitle()
        );

        paymentTitle.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        JLabel paymentAmount = new JLabel(
            "₱" + formatter.format(payment.getPaymentAmount())
        );

        paymentAmount.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        topPanel.add(paymentTitle, BorderLayout.WEST);
        topPanel.add(paymentAmount, BorderLayout.EAST);

        JLabel borrowerLabel = new JLabel(
            "Borrower: " + payment.getPaymentBorrowerName()
        );

        JLabel loanLabel = new JLabel(
            "Loan Account ID: " + payment.getPaymentLoanAccountID()
        );

        JLabel dateLabel = new JLabel(
            "Date: " + payment.getPaymentDate()
        );

        JLabel methodLabel = new JLabel(
            "Method: " + payment.getPaymentMethod()
        );

        JLabel idLabel = new JLabel(
            "Payment ID: " + payment.getPaymentID()
        );

        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridLayout(0, 2, 8, 5));
        detailsPanel.setOpaque(false);

        detailsPanel.add(borrowerLabel);
        detailsPanel.add(loanLabel);
        detailsPanel.add(dateLabel);
        detailsPanel.add(methodLabel);
        detailsPanel.add(idLabel);

        add(topPanel, BorderLayout.NORTH);
        add(detailsPanel, BorderLayout.CENTER);
    }
}