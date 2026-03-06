package com.oceanview.dao.impl;

import com.oceanview.config.DatabaseConfig;
import com.oceanview.dao.ReservationDAO;
import com.oceanview.model.Guest;
import com.oceanview.model.Reservation;
import com.oceanview.model.Room;
import com.oceanview.model.RoomType;
import com.oceanview.util.DateUtil;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAOImpl implements ReservationDAO {

    @Override
    public Reservation getById(int id) throws SQLException {
        String sql = getBaseQuery() + " WHERE r.reservation_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToReservation(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Reservation> getAll() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String sql = getBaseQuery();
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                reservations.add(mapResultSetToReservation(rs));
            }
        }
        return reservations;
    }

    @Override
    public int save(Reservation reservation) throws SQLException {
        String sql = "INSERT INTO reservations (guest_id, room_id, check_in_date, check_out_date, number_of_guests, special_requests, status, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, reservation.getGuestId());
            stmt.setInt(2, reservation.getRoomId());
            stmt.setDate(3, DateUtil.toSqlDate(reservation.getCheckInDate()));
            stmt.setDate(4, DateUtil.toSqlDate(reservation.getCheckOutDate()));
            stmt.setInt(5, reservation.getNumberOfGuests());
            stmt.setString(6, reservation.getSpecialRequests());
            stmt.setString(7, reservation.getStatus() != null ? reservation.getStatus() : "PENDING");
            stmt.setInt(8, reservation.getCreatedBy());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating reservation failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating reservation failed, no ID obtained.");
                }
            }
        }
    }

    @Override
    public void update(Reservation reservation) throws SQLException {
        String sql = "UPDATE reservations SET status = ?, check_in_date = ?, check_out_date = ?, room_id = ?, updated_at = CURRENT_TIMESTAMP WHERE reservation_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, reservation.getStatus());
            stmt.setDate(2, DateUtil.toSqlDate(reservation.getCheckInDate()));
            stmt.setDate(3, DateUtil.toSqlDate(reservation.getCheckOutDate()));
            stmt.setInt(4, reservation.getRoomId());
            stmt.setInt(5, reservation.getReservationId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "UPDATE reservations SET status = 'CANCELLED' WHERE reservation_id = ?"; // Soft delete usually
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public boolean checkAvailability(int roomId, LocalDate checkIn, LocalDate checkOut) throws SQLException {
        String sql = "SELECT CheckRoomAvailability(?, ?, ?)";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, roomId);
            stmt.setDate(2, DateUtil.toSqlDate(checkIn));
            stmt.setDate(3, DateUtil.toSqlDate(checkOut));
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
        }
        return false;
    }

    @Override
    public List<Reservation> getByGuestName(String guestName) throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String sql = getBaseQuery() + " WHERE g.full_name LIKE ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + guestName + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    reservations.add(mapResultSetToReservation(rs));
                }
            }
        }
        return reservations;
    }

    @Override
    public Reservation getByReservationNumber(String reservationNumber) throws SQLException {
        String sql = getBaseQuery() + " WHERE r.reservation_number = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, reservationNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToReservation(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Reservation> getRecentReservations(int limit) throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String sql = getBaseQuery() + " ORDER BY r.created_at DESC LIMIT ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    reservations.add(mapResultSetToReservation(rs));
                }
            }
        }
        return reservations;
    }

    private String getBaseQuery() {
        return "SELECT r.*, g.full_name, g.contact_number, g.email, rm.room_number, rt.type_name " +
               "FROM reservations r " +
               "JOIN guests g ON r.guest_id = g.guest_id " +
               "JOIN rooms rm ON r.room_id = rm.room_id " +
               "JOIN room_types rt ON rm.room_type_id = rt.room_type_id";
    }

    private Reservation mapResultSetToReservation(ResultSet rs) throws SQLException {
        Reservation reservation = new Reservation();
        reservation.setReservationId(rs.getInt("reservation_id"));
        reservation.setReservationNumber(rs.getString("reservation_number"));
        reservation.setGuestId(rs.getInt("guest_id"));
        reservation.setRoomId(rs.getInt("room_id"));
        reservation.setCheckInDate(DateUtil.toLocalDate(rs.getDate("check_in_date")));
        reservation.setCheckOutDate(DateUtil.toLocalDate(rs.getDate("check_out_date")));
        reservation.setNumberOfGuests(rs.getInt("number_of_guests"));
        reservation.setSpecialRequests(rs.getString("special_requests"));
        reservation.setStatus(rs.getString("status"));
        reservation.setCreatedBy(rs.getInt("created_by"));
        reservation.setCreatedAt(rs.getTimestamp("created_at"));
        
        // Populate nested objects for display
        Guest guest = new Guest();
        guest.setGuestId(rs.getInt("guest_id"));
        guest.setFullName(rs.getString("full_name"));
        guest.setContactNumber(rs.getString("contact_number"));
        guest.setEmail(rs.getString("email"));
        reservation.setGuest(guest);
        
        Room room = new Room();
        room.setRoomId(rs.getInt("room_id"));
        room.setRoomNumber(rs.getString("room_number"));
        
        RoomType type = new RoomType();
        type.setTypeName(rs.getString("type_name"));
        room.setRoomType(type);
        
        reservation.setRoom(room);
        
        return reservation;
    }
}
