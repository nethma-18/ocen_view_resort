package com.oceanview.service;

import com.oceanview.dao.ReservationDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.Reservation;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class ReservationService {
    private ReservationDAO reservationDAO = DAOFactory.getReservationDAO();

    public boolean isRoomAvailable(int roomId, String checkIn, String checkOut) {
        try {
            return reservationDAO.checkAvailability(roomId, LocalDate.parse(checkIn), LocalDate.parse(checkOut));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String createReservation(Reservation reservation) throws SQLException {
        int id = reservationDAO.save(reservation);
        // Fetch back to get the generated reservation number
        Reservation created = reservationDAO.getById(id);
        return created != null ? created.getReservationNumber() : null;
    }

    public List<Reservation> getAllReservations() {
        try {
            return reservationDAO.getAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public Reservation getReservationByNumber(String number) {
        try {
            return reservationDAO.getByReservationNumber(number);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Reservation> getRecentReservations(int limit) {
        try {
            return reservationDAO.getRecentReservations(limit);
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
