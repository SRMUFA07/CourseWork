package org.example.coursework.service;

import java.util.regex.Pattern;

public class PasswordValidator {
    private static final Pattern STRONG_PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$"
    );

    public boolean isValid(String password) {
        return password != null && STRONG_PASSWORD_PATTERN.matcher(password).matches();
    }

    public String getRequirementsText() {
        return "Пароль должен быть не короче 8 символов и содержать цифру, заглавную букву и специальный символ.";
    }
}
