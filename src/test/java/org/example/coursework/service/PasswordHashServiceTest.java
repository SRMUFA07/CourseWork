package org.example.coursework.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordHashServiceTest {
    private final PasswordHashService passwordHashService = new PasswordHashService();

    @Test
    void matchesPasswordAgainstGeneratedHash() {
        String hash = passwordHashService.hash("Admin#2026");

        assertTrue(passwordHashService.matches("Admin#2026", hash));
        assertFalse(passwordHashService.matches("Wrong#2026", hash));
    }

    @Test
    void createsDifferentHashesForSamePassword() {
        String firstHash = passwordHashService.hash("Admin#2026");
        String secondHash = passwordHashService.hash("Admin#2026");

        assertNotEquals(firstHash, secondHash);
    }

    @Test
    void matchesPasswordAgainstSqlDumpHash() {
        String sqlDumpHash = "pbkdf2_sha256$120000$e2aRYCv89iIXCWu1On3bCA==$/UAkVVakbkybp19rIhLc4+BzhQtN/bhqnzAXIhiuq1s=";

        assertTrue(passwordHashService.matches("Admin#2026", sqlDumpHash));
        assertFalse(passwordHashService.matches("admin#2026", sqlDumpHash));
    }
}
