package hotel.nexus.dao;

import hotel.nexus.model.Reservation;
import hotel.nexus.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationSQLImpl implements ReservationDAO{


    @Override
    public void saveReservation(Reservation reservation) throws SQLException {

        String slq = "INSERT INTO reservations(guest_id,room_id,check_in,check_out,status) VALUES(?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(slq)) {

            ps.setInt(1,reservation.getGuestId());
            ps.setInt(2,reservation.getRoomId());
            ps.setDate(3,Date.valueOf(reservation.getCheckIn()));
            ps.setDate(4, Date.valueOf(reservation.getCheckOut()));
            ps.setString(5,reservation.getStatus());

            ps.executeUpdate();
        }
    }

    @Override
    public Reservation findReservationById(int id) throws SQLException{

        String sql = "SELECT * FROM reservations WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Reservation rv = new Reservation();

                rv.setId(rs.getInt("id"));
                rv.setGuestId(rs.getInt("guest_id"));
                rv.setRoomId(rs.getInt("room_id"));
                rv.setCheckIn(rs.getDate("check_in").toLocalDate());
                rv.setCheckOut(rs.getDate("check_out").toLocalDate());
                rv.setStatus(rs.getString("status"));

                return rv;
            }
        }
        return null;
    }

    @Override
    public List<Reservation> getAllReservations() throws SQLException{

        String sql = "SELECT * FROM reservations";

        List <Reservation> reservations = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Reservation reservation = new Reservation();

                reservation.setId(rs.getInt("id"));
                reservation.setGuestId(rs.getInt("guest_id"));
                reservation.setRoomId(rs.getInt("room_id"));
                reservation.setCheckIn(rs.getDate("check_in").toLocalDate());
                reservation.setCheckOut(rs.getDate("check_out").toLocalDate());
                reservation.setStatus(rs.getString("status"));

                reservations.add(reservation);
            }
        }

        return reservations;
    }

    @Override
    public void updateReservationStatus(int id, String status) throws SQLException {

        String sql = "UPDATE reservations SET status =? WHERE id =?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();
        }
    }

    @Override
    public List<Reservation> findReservationsByRoom(int roomId) throws SQLException{

        List<Reservation> reservations = new ArrayList<>();

        String sql = "SELECT * FROM reservations WHERE room_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roomId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Reservation r = new Reservation();

                r.setId(rs.getInt("id"));
                r.setGuestId(rs.getInt("guest_id"));
                r.setRoomId(rs.getInt("room_id"));
                r.setCheckIn(rs.getDate("check_in").toLocalDate());
                r.setCheckOut(rs.getDate("check_out").toLocalDate());
                r.setStatus(rs.getString("status"));

                reservations.add(r);
            }

        }

        return reservations;
    }
}
