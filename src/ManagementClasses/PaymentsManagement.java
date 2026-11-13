package ManagementClasses;

import DomainClasses.PaymentDetails;
import DataStorageClasses.PaymentDataManagement;

import java.sql.SQLException;
import java.math.BigDecimal;

import java.util.HashMap;
import java.time.LocalDateTime;

public class PaymentsManagement {

    private static PaymentDataManagement paymentDataManagement;
    
    public PaymentsManagement() {

        paymentDataManagement = new PaymentDataManagement();
    }

    public LocalDateTime getPaymentOfCreation_temp(int paymentID) throws SQLException {

        PaymentDetails payment = paymentDataManagement.getPayment(paymentID);

        return payment.getPaymentDateOfCreation();
    }

    public int createPayment(
        String paymentTitle_temp,
        int paymentLoanAccountID_temp,
        BigDecimal paymentAmount_temp,
        String paymentMethod_temp
    ) throws SQLException {
        
        int paymentID_temp = paymentDataManagement.insertPayment(
                paymentTitle_temp,
                paymentLoanAccountID_temp,
                paymentAmount_temp,
                paymentMethod_temp
        );

        return paymentID_temp;
    }

    public PaymentDetails getPaymentByID(int paymentID_temp) throws SQLException {

        return paymentDataManagement.getPayment(paymentID_temp);
    }

    public void deletePaymentDetails(int paymentID_temp) throws SQLException {

        paymentDataManagement.deletePayment(paymentID_temp);
    }

    public HashMap<Integer, PaymentDetails> getAllPayments() throws SQLException {

        return paymentDataManagement.getPaymentsDatabase();
    }
}
