package com.oceanview.controller;

import java.io.IOException;
import java.util.Collections;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.oceanview.service.ReservationService;
import com.oceanview.service.RoomService;

public class DashboardServlet extends HttpServlet {

    private ReservationService reservationService = new ReservationService();
    private RoomService roomService = new RoomService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("totalReservations", reservationService.getAllReservations().size());
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("totalReservations", 0);
        }
        try {
            request.setAttribute("totalRooms", roomService.getAllRooms().size());
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("totalRooms", 0);
        }

        try {
            request.setAttribute("recentActivity", reservationService.getRecentReservations(5));
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("recentActivity", Collections.emptyList());
        }

        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
    }
}
