package com.oceanview.dao;

import com.oceanview.model.Reservation;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface ReservationDAO extends BaseDAO<Reservation> {
    boolean checkAvailability(int roomId, LocalDate checkIn, LocalDate checkOut) throws SQLException;
    List<Reservation> getRecentReservations(int limit) throws SQLException;
    List<Reservation> getByGuestName(String guestName) throws SQLException;
    Reservation getByReservationNumber(String reservationNumber) throws SQLException;
}
