package hotel.nexus.dao;

import hotel.nexus.model.User;

import java.sql.SQLException;

public interface UserDAO {

    User findByUsername(String username) throws SQLException;

    void saveUser(User user) throws SQLException;

}
