package com.oceanview.service;

import com.oceanview.dao.UserDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.User;
import com.oceanview.util.PasswordUtil;
import java.sql.SQLException;
import java.sql.Timestamp;

public class AuthenticationService {
    private UserDAO userDAO = DAOFactory.getUserDAO();

    public User authenticate(String username, String password) {
        try {
            User user = userDAO.getByUsername(username);
            if (user != null && user.isActive() && PasswordUtil.verifyPassword(password, user.getPassword())) {
                user.setLastLogin(new Timestamp(System.currentTimeMillis()));
                userDAO.update(user);
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Authentication failed
    }
}
