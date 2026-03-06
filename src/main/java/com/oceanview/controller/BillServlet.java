package com.oceanview.controller;

import com.oceanview.model.Bill;
import com.oceanview.service.BillingService;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BillServlet extends HttpServlet {
    private BillingService billingService = new BillingService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String reservationIdStr = request.getParameter("reservationId");
        String action = request.getParameter("action");

        try {
            if ("download".equals(action)) {
                int billId = Integer.parseInt(request.getParameter("billId"));
                byte[] pdfBytes = billingService.generatePDFBill(billId);
                
                if (pdfBytes != null) {
                    response.setContentType("application/pdf");
                    response.setHeader("Content-Disposition", "attachment; filename=bill_" + billId + ".pdf");
                    response.setContentLength(pdfBytes.length);
                    try (OutputStream os = response.getOutputStream()) {
                        os.write(pdfBytes);
                    }
                } else {
                    response.getWriter().write("Error generating PDF");
                }
            } else if (reservationIdStr != null) {
                int reservationId = Integer.parseInt(reservationIdStr);
                // Calculate and get (or just get)
                Bill bill = billingService.calculateAndGenerateBill(reservationId);
                request.setAttribute("bill", bill);
                request.getRequestDispatcher("/WEB-INF/views/billing/view-bill.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
}
