package com.oceanview.util;

import java.time.LocalDate;
import com.oceanview.exception.ValidationException;

public class ValidationUtil {

    public static String sanitize(String input) {
        if (input == null) return null;
        return input.replaceAll("[<>'\"\\\\]", ""); // Basic sanitization
    }

    public static String validatePhone(String phone) throws ValidationException {
        if (phone == null || !phone.matches("^\\+?[0-9]{10,15}$")) {
            throw new ValidationException("Invalid phone number format");
        }
        return phone;
    }

    public static String validateEmail(String email) throws ValidationException {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidationException("Invalid email format");
        }
        return email;
    }

    public static boolean isValidDateRange(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) return false;
        
        // Check-in must be today or future (allowing reservation for today)
        boolean validCheckIn = !checkIn.isBefore(LocalDate.now());
        
        // Check-out must be after check-in
        boolean validRange = checkOut.isAfter(checkIn);
        
        return validCheckIn && validRange;
    }
}
