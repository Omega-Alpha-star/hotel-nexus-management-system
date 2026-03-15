package hotel.nexus.dao;

import hotel.nexus.model.User;
import hotel.nexus.util.DBConnection;

import java.sql.*;

public class UserSQLImpl implements UserDAO {

    @Override
    public User findByUsername(String username) throws SQLException{

        String sql = "SELECT * FROM users WHERE username = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));

                return user;
            }

        }

        return null;
    }

    @Override
    public void saveUser(User user) throws SQLException {

        String sql = "INSERT INTO users(username,password,role) VALUES(?,?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1,user.getUsername());
            ps.setString(2,user.getPassword());
            ps.setString(3,user.getRole());

            ps.executeUpdate();

        }
    }
}
