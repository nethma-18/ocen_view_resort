package com.oceanview.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.oceanview.factory.DAOFactory;
import com.oceanview.dao.RoomDAO;
import com.oceanview.model.Room;

public class RoomServlet extends HttpServlet {
    
    private RoomDAO roomDAO = DAOFactory.getRoomDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("availability".equals(action)) {
            String checkInStr = request.getParameter("checkIn");
            String checkOutStr = request.getParameter("checkOut");
            
            if (checkInStr != null && !checkInStr.isEmpty() && checkOutStr != null && !checkOutStr.isEmpty()) {
                try {
                    LocalDate checkIn = LocalDate.parse(checkInStr);
                    LocalDate checkOut = LocalDate.parse(checkOutStr);
                    
                    List<Room> availableRooms = roomDAO.getAvailableRooms(checkIn, checkOut);
                    request.setAttribute("availableRooms", availableRooms);
                    request.setAttribute("checkIn", checkInStr);
                    request.setAttribute("checkOut", checkOutStr);
                    
                } catch (Exception e) {
                    request.setAttribute("error", "Error loading available rooms: " + e.getMessage());
                }
            }
            
            request.getRequestDispatcher("/WEB-INF/views/room/availability.jsp").forward(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action parameter");
        }
    }
}
