package com.oceanview.service;

import com.oceanview.config.DatabaseConfig;
import com.oceanview.dao.BillDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.Bill;
import com.oceanview.util.PDFGenerator;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class BillingService {
    private BillDAO billDAO = DAOFactory.getBillDAO();

    public Bill calculateAndGenerateBill(int reservationId) throws SQLException {
        try (Connection conn = DatabaseConfig.getInstance().getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL CalculateBill(?, ?)}")) {
            
            stmt.setInt(1, reservationId);
            stmt.registerOutParameter(2, Types.DECIMAL);
            stmt.execute();
            
            // The stored procedure inserts/updates the bill table. 
            // Now we retrieve it.
            return billDAO.getByReservationId(reservationId);
        }
    }
    
    public Bill getBillByReservationId(int reservationId) {
        try {
            return billDAO.getByReservationId(reservationId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] generatePDFBill(int billId) {
        try {
            Bill bill = billDAO.getById(billId);
            if (bill != null) {
                return PDFGenerator.generateBillPDF(bill);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
