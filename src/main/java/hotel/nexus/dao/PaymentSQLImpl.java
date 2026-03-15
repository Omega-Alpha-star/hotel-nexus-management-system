package hotel.nexus.dao;

import hotel.nexus.model.Payment;
import hotel.nexus.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentSQLImpl implements PaymentDAO {

    @Override
    public void savePayment(Payment payment) throws SQLException {

        String sql = "INSERT INTO payments(reservation_id,amount,payment_date) VALUES(?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, payment.getReservationId());
            ps.setDouble(2, payment.getAmount());
            ps.setDate(3, Date.valueOf(payment.getPaymentDate()));

            ps.executeUpdate();
        }
    }

    @Override
    public List<Payment> getPaymentsByReservation(int reservationId) throws SQLException {

        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT * FROM payments WHERE reservation_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, reservationId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Payment p = new Payment();

                p.setId(rs.getInt("id"));
                p.setReservationId(rs.getInt("reservation_id"));
                p.setAmount(rs.getDouble("amount"));
                p.setPaymentDate(rs.getDate("payment_date").toLocalDate());

                payments.add(p);
            }

        }

        return payments;
    }
}
