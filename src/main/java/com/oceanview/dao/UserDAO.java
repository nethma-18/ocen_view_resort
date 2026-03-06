package com.oceanview.dao;

import com.oceanview.model.User;
import java.sql.SQLException;

public interface UserDAO extends BaseDAO<User> {
    User getByUsername(String username) throws SQLException;
}
