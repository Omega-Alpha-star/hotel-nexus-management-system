package hotel.nexus.service;

import hotel.nexus.dao.PaymentDAO;
import hotel.nexus.dao.PaymentSQLImpl;
import hotel.nexus.model.Payment;

import java.sql.SQLException;
import java.time.LocalDate;

public class PaymentService {

    private PaymentDAO paymentDAO = new PaymentSQLImpl();

    public void processPayment(int reservationId,double amount) throws SQLException {

        Payment payment = new Payment();

        payment.setReservationId(reservationId);
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDate.now());

        paymentDAO.savePayment(payment);
    }
}
