package org.example.coursework.service;

import org.example.coursework.dao.AppUserDao;
import org.example.coursework.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class AccountService {
    private final AppUserDao appUserDao;
    private final PasswordValidator passwordValidator;
    private final PasswordHashService passwordHashService;

    public AccountService() {
        this(new AppUserDao(), new PasswordValidator(), new PasswordHashService());
    }

    public AccountService(AppUserDao appUserDao, PasswordValidator passwordValidator,
                          PasswordHashService passwordHashService) {
        this.appUserDao = appUserDao;
        this.passwordValidator = passwordValidator;
        this.passwordHashService = passwordHashService;
    }

    public void updateRegistrationData(UserSession session, String login, String password) throws SQLException {
        if (session == null) {
            throw new SecurityException("Пользователь не авторизован.");
        }

        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Логин не должен быть пустым.");
        }

        String trimmedLogin = login.trim();
        boolean shouldUpdateLogin = !session.getUser().getLogin().equals(trimmedLogin);
        boolean shouldUpdatePassword = password != null && !password.isBlank();
        String passwordHash = null;

        if (shouldUpdatePassword && !passwordValidator.isValid(password)) {
            throw new IllegalArgumentException(passwordValidator.getRequirementsText());
        }

        if (shouldUpdatePassword) {
            passwordHash = passwordHashService.hash(password);
        }

        Connection connection = DatabaseConnection.getInstance().getConnection();
        boolean oldAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);

            if (shouldUpdateLogin) {
                appUserDao.updateLogin(session.getUser().getIdUser(), trimmedLogin);
            }

            if (shouldUpdatePassword) {
                appUserDao.updatePasswordHash(session.getUser().getIdUser(), passwordHash);
            }

            connection.commit();

            if (shouldUpdateLogin) {
                session.getUser().setLogin(trimmedLogin);
            }

            if (shouldUpdatePassword) {
                session.getUser().setPasswordHash(passwordHash);
            }
        } catch (SQLException | RuntimeException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.setAutoCommit(oldAutoCommit);
        }
    }
}
