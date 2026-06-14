package org.example.coursework.service;

import java.sql.SQLException;
import java.util.Optional;

public class AuthServiceTestRunner {
    public static void main(String[] args) {
        AuthService authService = new AuthService();

        try {
            Optional<UserSession> session = authService.login("admin", "Admin#2026");
            System.out.println("Admin login success: " + session.isPresent());

            if (session.isPresent()) {
                System.out.println("Admin has ADMIN role: " + session.get().hasRole("ADMIN"));
            }
        } catch (SQLException exception) {
            System.err.println("Auth service test failed.");
            System.err.println(exception.getMessage());
        }
    }
}
