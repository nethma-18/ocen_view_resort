package com.oceanview.controller;

import com.oceanview.dao.RoomDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.Guest;
import com.oceanview.model.Reservation;
import com.oceanview.model.User;
import com.oceanview.service.GuestService;
import com.oceanview.service.ReservationService;
import com.oceanview.util.ValidationUtil;
import java.io.IOException;
import java.time.LocalDate;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ReservationServlet extends HttpServlet {
    private ReservationService reservationService = new ReservationService();
    private GuestService guestService = new GuestService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("new".equals(action)) {
            request.getRequestDispatcher("/WEB-INF/views/reservation/new-reservation.jsp").forward(request, response);
        } else if ("view".equals(action)) {
            String id = request.getParameter("id"); // Reservation Number
            Reservation res = reservationService.getReservationByNumber(id);
            request.setAttribute("reservation", res);
            request.getRequestDispatcher("/WEB-INF/views/reservation/view-reservation.jsp").forward(request, response);
        } else {
            request.setAttribute("reservations", reservationService.getAllReservations());
            request.getRequestDispatcher("/WEB-INF/views/reservation/reservation-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Basic parameter retrieval and validation
            String guestName = ValidationUtil.sanitize(request.getParameter("guestName"));
            String contact = ValidationUtil.validatePhone(request.getParameter("contact"));
            String checkIn = request.getParameter("checkInDate");
            String checkOut = request.getParameter("checkOutDate");
            int roomId = Integer.parseInt(request.getParameter("roomId"));
            int guests = Integer.parseInt(request.getParameter("numGuests"));
            
            LocalDate inDate = LocalDate.parse(checkIn);
            LocalDate outDate = LocalDate.parse(checkOut);
            
            if (!outDate.isAfter(inDate)) {
                request.setAttribute("error", "Check-out date must be after check-in date.");
                request.getRequestDispatcher("/WEB-INF/views/reservation/new-reservation.jsp").forward(request, response);
                return;
            }

            RoomDAO roomDAO = DAOFactory.getRoomDAO();
            if (roomDAO.getById(roomId) == null) {
                request.setAttribute("error", "Invalid Room ID. Please use the 'Room Availability' page to find a valid ID.");
                request.getRequestDispatcher("/WEB-INF/views/reservation/new-reservation.jsp").forward(request, response);
                return;
            }

            if (!reservationService.isRoomAvailable(roomId, checkIn, checkOut)) {
                request.setAttribute("error", "Room not available for selected dates");
                request.getRequestDispatcher("/WEB-INF/views/reservation/new-reservation.jsp").forward(request, response);
                return;
            }

            // Create Guest
            Guest guest = new Guest();
            guest.setFullName(guestName);
            guest.setContactNumber(contact);
            guest.setAddress(request.getParameter("address"));
            guest.setEmail(request.getParameter("email"));
            // ... set other guest fields
            
            int guestId = guestService.addGuest(guest);

            // Create Reservation
            Reservation reservation = new Reservation();
            reservation.setGuestId(guestId);
            reservation.setRoomId(roomId);
            reservation.setCheckInDate(LocalDate.parse(checkIn));
            reservation.setCheckOutDate(LocalDate.parse(checkOut));
            reservation.setNumberOfGuests(guests);
            reservation.setSpecialRequests(request.getParameter("specialRequests"));
            
            User currentUser = (User) request.getSession().getAttribute("user");
            reservation.setCreatedBy(currentUser.getUserId());

            String reservationNum = reservationService.createReservation(reservation);
            
            response.sendRedirect("reservation?action=view&id=" + reservationNum);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error creating reservation: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }
}
