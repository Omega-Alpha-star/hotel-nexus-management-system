package hotel.nexus.dao;

import hotel.nexus.model.RoomType;
import hotel.nexus.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomTypeSQLImpl implements RoomTypeDAO{
    @Override
    public List<RoomType> getAllRoomTypes() throws SQLException {

        List <RoomType> types = new ArrayList<>();

        String sql = "SELECT * FROM room_types";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                RoomType type =new RoomType();

                type.setId(rs.getInt("id"));
                type.setName(rs.getString("name"));
                type.setPrice(rs.getDouble("price"));

                types.add(type);
            }
        }
        return types;
    }

    @Override
    public RoomType findRoomTypeById(int id) throws SQLException {

        String sql = "SELECT * FROM room_types WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                RoomType type = new RoomType();

                type.setId(rs.getInt("id"));
                type.setName(rs.getString("name"));
                type.setPrice(rs.getDouble("price"));

                return type;
            }
        }
        return null;
    }
}
