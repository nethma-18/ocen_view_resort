package com.oceanview.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    
    /**
     * Hash a password using BCrypt.
     * @param plainPassword The plain text password
     * @return The hashed password
     */
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
    }

    /**
     * Verify a password against a hash.
     * @param plainPassword The plain text password
     * @param hashedPassword The stored hashed password
     * @return true if matches, false otherwise
     */
    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        if (hashedPassword == null || !hashedPassword.startsWith("$2")) {
            return false;
        }
        
        // jBCrypt 0.4 only supports $2a$, but modern hashes use $2y$ or $2b$
        // We can safely replace the version indicator for checking
        String normalizedHash = hashedPassword;
        if (hashedPassword.startsWith("$2y$") || hashedPassword.startsWith("$2b$")) {
            normalizedHash = "$2a$" + hashedPassword.substring(4);
        }
        
        try {
            return BCrypt.checkpw(plainPassword, normalizedHash);
        } catch (IllegalArgumentException e) {
            System.err.println("BCrypt Error: " + e.getMessage());
            return false;
        }
    }
}
