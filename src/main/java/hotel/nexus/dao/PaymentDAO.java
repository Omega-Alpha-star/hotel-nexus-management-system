package hotel.nexus.dao;

import hotel.nexus.model.Payment;

import java.sql.SQLException;
import java.util.List;

public interface PaymentDAO {

    void savePayment(Payment payment) throws SQLException;

    List<Payment> getPaymentsByReservation(int reservationId) throws SQLException;
}
