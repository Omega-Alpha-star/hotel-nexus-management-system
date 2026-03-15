package hotel.nexus.dao;

import hotel.nexus.model.Room;
import hotel.nexus.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomSQLImpl implements RoomDAO{


    @Override
    public List<Room> getAllRooms() throws SQLException {

        List <Room> rooms = new ArrayList<>();

        String sql = "SELECT * FROM rooms";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Room room = new Room();

                room.setId(rs.getInt("id"));
                room.setRoomNumber(rs.getInt("room_number"));
                room.setTypeId(rs.getInt("type_id"));
                room.setStatus(rs.getString("status"));

                rooms.add(room);
            }
        }

        return rooms;
    }

    @Override
    public List<Room> getAvailableRooms() throws SQLException {

        List <Room> rooms = new ArrayList<>();

        String sql = "SELECT * FROM rooms WHERE status = 'AVAILABLE'";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Room room = new Room();

                room.setId(rs.getInt("id"));
                room.setRoomNumber(rs.getInt("room_number"));
                room.setTypeId(rs.getInt("type_id"));
                room.setStatus(rs.getString("status"));

                rooms.add(room);
            }
        }

        return rooms;
    }

    @Override
    public Room findRoomById(int id) throws SQLException {

        String sql = "SELECT * FROM rooms WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Room room = new Room();

                room.setId(rs.getInt("id"));
                room.setRoomNumber(rs.getInt("room_number"));
                room.setTypeId(rs.getInt("type_id"));
                room.setStatus(rs.getString("status"));

                return room;
            }
        }
        return null;
    }

    @Override
    public void updateRoomStatus(int roomId, String status) throws SQLException {

        String sql = "UPDATE rooms SET status =? WHERE id =?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, roomId);

            ps.executeUpdate();
        }
    }
}
