package com.oceanview.service;

import com.oceanview.dao.GuestDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.Guest;
import java.sql.SQLException;

public class GuestService {
    private GuestDAO guestDAO = DAOFactory.getGuestDAO();

    public int addGuest(Guest guest) throws SQLException {
        return guestDAO.save(guest);
    }
}
