package hotel.nexus.service;

import hotel.nexus.dao.UserDAO;
import hotel.nexus.dao.UserSQLImpl;
import hotel.nexus.model.User;
import hotel.nexus.util.PasswordUtil;

import java.sql.SQLException;

public class UserService {

    private UserDAO userDAO = new UserSQLImpl();

    public User login (String username, String password) throws SQLException {

        User user = userDAO.findByUsername(username);

        if (user == null) return null;

        boolean valid = PasswordUtil.checkPassword(password, user.getPassword());

        if (valid) return user;

        return null;
    }

    public void createUser(String username, String password, String role) throws SQLException {

        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setRole(role);

        userDAO.saveUser(user);
    }
}
