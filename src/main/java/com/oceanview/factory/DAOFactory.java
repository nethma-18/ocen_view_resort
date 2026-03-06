package com.oceanview.factory;

import com.oceanview.dao.*;
import com.oceanview.dao.impl.*;

public class DAOFactory {
    
    public static UserDAO getUserDAO() {
        return new UserDAOImpl();
    }

    public static GuestDAO getGuestDAO() {
        return new GuestDAOImpl();
    }

    public static RoomDAO getRoomDAO() {
        return new RoomDAOImpl();
    }

    public static ReservationDAO getReservationDAO() {
        return new ReservationDAOImpl();
    }

    public static BillDAO getBillDAO() {
        return new BillDAOImpl();
    }
}
