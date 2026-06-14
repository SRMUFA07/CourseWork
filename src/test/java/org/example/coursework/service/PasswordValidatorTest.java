package org.example.coursework.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordValidatorTest {
    private final PasswordValidator passwordValidator = new PasswordValidator();

    @Test
    void acceptsPasswordWithRequiredComplexity() {
        assertTrue(passwordValidator.isValid("Admin#2026"));
    }

    @Test
    void rejectsPasswordShorterThanEightCharacters() {
        assertFalse(passwordValidator.isValid("Adm#26"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordValidator.isValid("Admin#Pass"));
    }

    @Test
    void rejectsPasswordWithoutUppercaseLetter() {
        assertFalse(passwordValidator.isValid("admin#2026"));
    }

    @Test
    void rejectsPasswordWithoutSpecialCharacter() {
        assertFalse(passwordValidator.isValid("Admin2026"));
    }
}
