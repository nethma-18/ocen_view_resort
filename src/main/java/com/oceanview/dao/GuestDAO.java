package com.oceanview.dao;

import com.oceanview.model.Guest;
import java.sql.SQLException;
import java.util.List;

public interface GuestDAO extends BaseDAO<Guest> {
    List<Guest> searchByName(String name) throws SQLException;
}
