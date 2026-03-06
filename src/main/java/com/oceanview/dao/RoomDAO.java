package com.oceanview.dao;

import com.oceanview.model.Room;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface RoomDAO extends BaseDAO<Room> {
    List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) throws SQLException;
}
