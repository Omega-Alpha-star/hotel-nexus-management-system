package hotel.nexus.dao;

import hotel.nexus.model.Reservation;

import java.sql.SQLException;
import java.util.List;

public interface ReservationDAO {

    void saveReservation(Reservation reservation) throws SQLException;

    Reservation findReservationById(int id) throws SQLException;

    List<Reservation> getAllReservations() throws SQLException;

    void updateReservationStatus(int id, String status) throws SQLException;

    List<Reservation> findReservationsByRoom(int roomId) throws SQLException;

}
