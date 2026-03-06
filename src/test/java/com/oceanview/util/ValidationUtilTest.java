package com.oceanview.util;

import com.oceanview.exception.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ValidationUtil Tests")
public class ValidationUtilTest {

    @Test
    @DisplayName("Should remove dangerous XSS characters")
    public void testSanitizeXssCharacters() {
        String input = "<script>alert('XSS')</script>";
        String result = ValidationUtil.sanitize(input);
        assertEquals("scriptalert(XSS)/script", result);
    }

    @Test
    @DisplayName("Should accept valid phone format and reject invalid")
    public void testValidatePhone() {
        assertDoesNotThrow(() -> {
            ValidationUtil.validatePhone("+12345678901");
        });
        
        assertThrows(ValidationException.class, () -> {
            ValidationUtil.validatePhone("123");
        });
    }

    @Test
    @DisplayName("Should accept valid email format and reject invalid")
    public void testValidateEmail() {
        assertDoesNotThrow(() -> {
            ValidationUtil.validateEmail("guest@oceanview.com");
        });
        
        assertThrows(ValidationException.class, () -> {
            ValidationUtil.validateEmail("guest-oceanview.com");
        });
    }

    @Test
    @DisplayName("Should validate correct date ranges")
    public void testIsValidDateRange() {
        LocalDate today = LocalDate.now();
        LocalDate future = today.plusDays(2);
        LocalDate past = today.minusDays(1);
        
        assertTrue(ValidationUtil.isValidDateRange(today, future));
        assertFalse(ValidationUtil.isValidDateRange(past, future));
    }
}
