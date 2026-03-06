package com.oceanview.dao;

import com.oceanview.model.Bill;
import java.sql.SQLException;

public interface BillDAO extends BaseDAO<Bill> {
    Bill getByReservationId(int reservationId) throws SQLException;
}
