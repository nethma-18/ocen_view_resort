package com.oceanview.service;

import com.oceanview.dao.RoomDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.Room;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class RoomService {
    private RoomDAO roomDAO = DAOFactory.getRoomDAO();

    public List<Room> getAllRooms() {
        try {
            return roomDAO.getAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        try {
            return roomDAO.getAvailableRooms(checkIn, checkOut);
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
    
    public Room getRoomById(int id) {
        try {
            return roomDAO.getById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
