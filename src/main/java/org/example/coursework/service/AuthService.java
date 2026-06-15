package org.example.coursework.service;

import org.example.coursework.dao.AppUserDao;
import org.example.coursework.dao.RoleDao;
import org.example.coursework.model.AppUser;
import org.example.coursework.model.Role;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class AuthService {
    private final AppUserDao appUserDao;
    private final RoleDao roleDao;
    private final PasswordValidator passwordValidator;
    private final PasswordHashService passwordHashService;

    public AuthService() {
        this(new AppUserDao(), new RoleDao(), new PasswordValidator(), new PasswordHashService());
    }

    public AuthService(AppUserDao appUserDao, RoleDao roleDao, PasswordValidator passwordValidator,
                       PasswordHashService passwordHashService) {
        this.appUserDao = appUserDao;
        this.roleDao = roleDao;
        this.passwordValidator = passwordValidator;
        this.passwordHashService = passwordHashService;
    }

    public Optional<UserSession> login(String login, String password) throws SQLException {
        if (login == null || login.isBlank() || password == null) {
            return Optional.empty();
        }

        Optional<AppUser> user = appUserDao.findByLogin(login);
        if (user.isEmpty() || !passwordHashService.matches(password, user.get().getPasswordHash())) {
            return Optional.empty();
        }

        List<Role> roles = roleDao.findByUserId(user.get().getIdUser());
        return Optional.of(new UserSession(user.get(), roles));
    }

    public boolean isNewPasswordValid(String password) {
        return passwordValidator.isValid(password);
    }
}
