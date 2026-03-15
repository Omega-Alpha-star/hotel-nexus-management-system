package hotel.nexus.dao;

import hotel.nexus.model.Guest;
import hotel.nexus.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GuestSQLImpl implements GuestDAO {


    @Override
    public void saveGuest(Guest guest) throws SQLException {

        String sql = "INSERT INTO guests(name, surname, national_id, phone, email) VALUES(?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, guest.getName());
            ps.setString(2, guest.getSurname());
            ps.setString(3, guest.getNationalId());
            ps.setString(4, guest.getPhone());
            ps.setString(5, guest.getEmail());

            ps.executeUpdate();
        }
    }

    @Override
    public Guest findGuestById(int id) throws SQLException {

        String sql = "SELECT * FROM guests WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql) ){

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Guest guest = new Guest();

                guest.setId(rs.getInt("id"));
                guest.setName(rs.getString("name"));
                guest.setSurname(rs.getString("surname"));
                guest.setNationalId(rs.getString("national_id"));
                guest.setPhone(rs.getString("phone"));
                guest.setEmail(rs.getString("email"));

                return guest;
            }
        }

        return null;
    }

    @Override
    public List<Guest> getAllGuests() throws SQLException {

        List<Guest> guests = new ArrayList<>();

        String sql = "SELECT * FROM guests";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Guest guest = new Guest();

                guest.setId(rs.getInt("id"));
                guest.setName(rs.getString("name"));
                guest.setSurname(rs.getString("surname"));
                guest.setNationalId(rs.getString("national_id"));
                guest.setPhone(rs.getString("phone"));
                guest.setEmail(rs.getString("email"));

                guests.add(guest);
            }

        }
        return guests;
    }
}
