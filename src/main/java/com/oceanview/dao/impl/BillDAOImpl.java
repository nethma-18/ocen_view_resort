package com.oceanview.dao.impl;

import com.oceanview.config.DatabaseConfig;
import com.oceanview.dao.BillDAO;
import com.oceanview.model.Bill;
import com.oceanview.model.Guest;
import com.oceanview.model.Reservation;
import com.oceanview.util.DateUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAOImpl implements BillDAO {

    @Override
    public Bill getById(int id) throws SQLException {
        String sql = getBaseQuery() + " WHERE b.bill_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBill(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Bill> getAll() throws SQLException {
        List<Bill> bills = new ArrayList<>();
        String sql = getBaseQuery();
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                bills.add(mapResultSetToBill(rs));
            }
        }
        return bills;
    }

    @Override
    public int save(Bill bill) throws SQLException {
        // Usually called via stored procedure, but basic insert:
        String sql = "INSERT INTO bills (reservation_id, total_nights, room_charges, tax_amount, service_charges, discount, total_amount, payment_status, payment_method) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, bill.getReservationId());
            stmt.setInt(2, bill.getTotalNights());
            stmt.setBigDecimal(3, bill.getRoomCharges());
            stmt.setBigDecimal(4, bill.getTaxAmount());
            stmt.setBigDecimal(5, bill.getServiceCharges());
            stmt.setBigDecimal(6, bill.getDiscount());
            stmt.setBigDecimal(7, bill.getTotalAmount());
            stmt.setString(8, bill.getPaymentStatus());
            stmt.setString(9, bill.getPaymentMethod());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating bill failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating bill failed, no ID obtained.");
                }
            }
        }
    }

    @Override
    public void update(Bill bill) throws SQLException {
        String sql = "UPDATE bills SET payment_status = ?, payment_method = ? WHERE bill_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, bill.getPaymentStatus());
            stmt.setString(2, bill.getPaymentMethod());
            stmt.setInt(3, bill.getBillId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        // Omitted
    }

    @Override
    public Bill getByReservationId(int reservationId) throws SQLException {
        String sql = getBaseQuery() + " WHERE b.reservation_id = ?";
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reservationId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBill(rs);
                }
            }
        }
        return null;
    }

    private String getBaseQuery() {
        return "SELECT b.*, r.reservation_number, g.full_name " +
               "FROM bills b " +
               "JOIN reservations r ON b.reservation_id = r.reservation_id " +
               "JOIN guests g ON r.guest_id = g.guest_id";
    }

    private Bill mapResultSetToBill(ResultSet rs) throws SQLException {
        Bill bill = new Bill();
        bill.setBillId(rs.getInt("bill_id"));
        bill.setReservationId(rs.getInt("reservation_id"));
        bill.setTotalNights(rs.getInt("total_nights"));
        bill.setRoomCharges(rs.getBigDecimal("room_charges"));
        bill.setTaxAmount(rs.getBigDecimal("tax_amount"));
        bill.setServiceCharges(rs.getBigDecimal("service_charges"));
        bill.setDiscount(rs.getBigDecimal("discount"));
        bill.setTotalAmount(rs.getBigDecimal("total_amount"));
        bill.setPaymentStatus(rs.getString("payment_status"));
        bill.setPaymentMethod(rs.getString("payment_method"));
        bill.setBillDate(rs.getTimestamp("bill_date"));
        
        Reservation res = new Reservation();
        res.setReservationId(rs.getInt("reservation_id"));
        res.setReservationNumber(rs.getString("reservation_number"));
        
        Guest guest = new Guest();
        guest.setFullName(rs.getString("full_name"));
        res.setGuest(guest);
        
        bill.setReservation(res);
        return bill;
    }
}
