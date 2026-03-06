package com.oceanview.api;

import com.google.gson.Gson;
import com.oceanview.model.Reservation;
import com.oceanview.service.ReservationService;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ReservationAPIServlet extends HttpServlet {
    private ReservationService reservationService = new ReservationService();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String pathInfo = request.getPathInfo();

        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                List<Reservation> reservations = reservationService.getAllReservations();
                response.getWriter().write(gson.toJson(reservations));
            } else {
                String id = pathInfo.substring(1);
                Reservation reservation = reservationService.getReservationByNumber(id);

                if (reservation != null) {
                    response.getWriter().write(gson.toJson(reservation));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    response.getWriter().write("{\"error\":\"Reservation not found\"}");
                }
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
