package DomainClasses;

import java.math.BigDecimal;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PaymentDetails implements Serializable {

    private static final long serialVersionUID = 1L;

    private int paymentID;
    private String paymentTitle;
    private int paymentLoanAccountID;
    private int paymentBorrowerID;
    private BigDecimal paymentAmount;
    private LocalDateTime paymentDateOfCreation;
    private String paymentMethod;

    public PaymentDetails(
        int paymentID_temp,
        String paymentTitle_temp,
        int paymentLoanAccountID_temp,
        int paymentBorrowerID_temp,
        BigDecimal paymentAmount_temp,
        LocalDateTime paymentDateOfCreation_temp,
        String paymentMethod_temp
    ) {
        paymentID = paymentID_temp;
        paymentTitle = paymentTitle_temp;
        paymentLoanAccountID = paymentLoanAccountID_temp;
        paymentBorrowerID = paymentBorrowerID_temp;
        paymentAmount = paymentAmount_temp;
        paymentDateOfCreation = paymentDateOfCreation_temp;
        paymentMethod = paymentMethod_temp;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public String getPaymentTitle() {
        return paymentTitle;
    }

    public int getPaymentLoanAccountID() {
        return paymentLoanAccountID;
    }

    public int getPaymentBorrowerID() {
        return paymentBorrowerID;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public LocalDateTime getPaymentDateOfCreation() {
        return paymentDateOfCreation;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
}