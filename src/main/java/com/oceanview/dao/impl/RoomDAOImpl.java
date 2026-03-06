package com.oceanview.dao.impl;

import com.oceanview.config.DatabaseConfig;
import com.oceanview.dao.RoomDAO;
import com.oceanview.model.Room;
import com.oceanview.model.RoomType;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RoomDAOImpl implements RoomDAO {

    @Override
    public Room getById(int id) throws SQLException {
        String sql = "SELECT r.*, rt.type_name, rt.base_price, rt.capacity, rt.description " +
                     "FROM rooms r " +
                     "JOIN room_types rt ON r.room_type_id = rt.room_type_id " +
                     "WHERE r.room_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRoom(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Room> getAll() throws SQLException {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT r.*, rt.type_name, rt.base_price, rt.capacity, rt.description " +
                     "FROM rooms r " +
                     "JOIN room_types rt ON r.room_type_id = rt.room_type_id";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rooms.add(mapResultSetToRoom(rs));
            }
        }
        return rooms;
    }

    @Override
    public int save(Room room) throws SQLException {
        // Implementation for adding new room if needed, omitted for brevity as not core flow
        return 0;
    }

    @Override
    public void update(Room room) throws SQLException {
        String sql = "UPDATE rooms SET status = ? WHERE room_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, room.getStatus());
            stmt.setInt(2, room.getRoomId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        // Omitted
    }

    @Override
    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) throws SQLException {
        List<Room> rooms = new ArrayList<>();
        // Query to find rooms that do NOT have conflicting reservations
        // Using logic: NOT IN (reservations overlapping with requested period)
        String sql = "SELECT r.*, rt.type_name, rt.base_price, rt.capacity, rt.description " +
                     "FROM rooms r " +
                     "JOIN room_types rt ON r.room_type_id = rt.room_type_id " +
                     "WHERE r.status = 'AVAILABLE' " +
                     "AND r.room_id NOT IN (" +
                     "    SELECT res.room_id FROM reservations res " +
                     "    WHERE res.status IN ('CONFIRMED', 'CHECKED_IN') " +
                     "    AND (" +
                     "        (res.check_in_date < ? AND res.check_out_date > ?)" +
                     "    )" +
                     ")";
                     
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(checkOut));
            stmt.setDate(2, java.sql.Date.valueOf(checkIn));
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    rooms.add(mapResultSetToRoom(rs));
                }
            }
        }
        return rooms;
    }

    private Room mapResultSetToRoom(ResultSet rs) throws SQLException {
        Room room = new Room();
        room.setRoomId(rs.getInt("room_id"));
        room.setRoomNumber(rs.getString("room_number"));
        room.setRoomTypeId(rs.getInt("room_type_id"));
        room.setFloorNumber(rs.getInt("floor_number"));
        room.setStatus(rs.getString("status"));
        
        RoomType type = new RoomType();
        type.setRoomTypeId(rs.getInt("room_type_id"));
        type.setTypeName(rs.getString("type_name"));
        type.setBasePrice(rs.getBigDecimal("base_price"));
        type.setCapacity(rs.getInt("capacity"));
        type.setDescription(rs.getString("description"));
        
        room.setRoomType(type);
        return room;
    }
}
