package org.example.coursework.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.coursework.model.Role;
import org.example.coursework.service.AuthService;
import org.example.coursework.service.UserSession;

import java.sql.SQLException;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainController {
    private final AuthService authService = new AuthService();
    private UserSession currentSession;

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    @FXML
    private Label userLabel;

    @FXML
    private Label rolesLabel;

    @FXML
    private Button loginButton;

    @FXML
    private Button logoutButton;

    @FXML
    private void initialize() {
        showLoggedOutState();
    }

    @FXML
    private void handleLogin() {
        String login = loginField.getText();
        String password = passwordField.getText();

        try {
            Optional<UserSession> session = authService.login(login, password);
            if (session.isPresent()) {
                currentSession = session.get();
                showLoggedInState();
                return;
            }

            statusLabel.setText("Неверный логин или пароль.");
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка подключения к базе данных.");
        }
    }

    @FXML
    private void handleLogout() {
        currentSession = null;
        passwordField.clear();
        showLoggedOutState();
    }

    private void showLoggedInState() {
        loginField.setDisable(true);
        passwordField.setDisable(true);
        loginButton.setDisable(true);
        logoutButton.setDisable(false);

        String roles = currentSession.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.joining(", "));

        userLabel.setText("Пользователь: " + currentSession.getUser().getLogin());
        rolesLabel.setText("Роли: " + roles);
        statusLabel.setText("Авторизация выполнена.");
    }

    private void showLoggedOutState() {
        loginField.setDisable(false);
        passwordField.setDisable(false);
        loginButton.setDisable(false);
        logoutButton.setDisable(true);

        userLabel.setText("Пользователь: не выполнен вход");
        rolesLabel.setText("Роли: -");
        statusLabel.setText("Введите логин и пароль.");
    }
}
