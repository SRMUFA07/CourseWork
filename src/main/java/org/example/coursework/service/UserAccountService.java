package org.example.coursework.service;

import org.example.coursework.dao.AppUserDao;
import org.example.coursework.dao.ClientDao;
import org.example.coursework.dao.RoleDao;
import org.example.coursework.dao.RoleUserDao;
import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.AppUser;
import org.example.coursework.model.Client;
import org.example.coursework.model.Role;
import org.example.coursework.model.RoleUser;
import org.example.coursework.model.UserAccount;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserAccountService {
    private static final String ADMIN_ROLE_NAME = "ADMIN";
    private static final String CLIENT_ROLE_NAME = "CLIENT";

    private final AppUserDao appUserDao;
    private final RoleDao roleDao;
    private final RoleUserDao roleUserDao;
    private final ClientDao clientDao;
    private final PasswordValidator passwordValidator;
    private final PasswordHashService passwordHashService;

    public UserAccountService() {
        this(new AppUserDao(), new RoleDao(), new RoleUserDao(), new ClientDao(),
                new PasswordValidator(), new PasswordHashService());
    }

    public UserAccountService(AppUserDao appUserDao, RoleDao roleDao, RoleUserDao roleUserDao,
                              ClientDao clientDao, PasswordValidator passwordValidator,
                              PasswordHashService passwordHashService) {
        this.appUserDao = appUserDao;
        this.roleDao = roleDao;
        this.roleUserDao = roleUserDao;
        this.clientDao = clientDao;
        this.passwordValidator = passwordValidator;
        this.passwordHashService = passwordHashService;
    }

    public List<UserAccount> findAll(UserSession session) throws SQLException {
        requireAdmin(session);

        List<UserAccount> accounts = new ArrayList<>();
        for (AppUser user : appUserDao.findAll()) {
            String roles = roleDao.findByUserId(user.getIdUser()).stream()
                    .map(Role::getName)
                    .reduce((left, right) -> left + ", " + right)
                    .orElse("");
            accounts.add(new UserAccount(user.getIdUser(), user.getLogin(), roles));
        }

        return accounts;
    }

    public long create(UserSession session, String login, String password, String roleName) throws SQLException {
        requireAdmin(session);
        validateLogin(login);
        validatePassword(password);
        String normalizedRoleName = normalizeRoleName(roleName);

        if (appUserDao.findByLogin(login.trim()).isPresent()) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует.");
        }

        Connection connection = DatabaseConnection.getInstance().getConnection();
        boolean oldAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);

            AppUser appUser = new AppUser(0, login.trim(), passwordHashService.hash(password));
            long idUser = appUserDao.create(appUser);

            Role role = roleDao.findByName(normalizedRoleName)
                    .orElseThrow(() -> new SQLException("Роль не найдена: " + normalizedRoleName));
            roleUserDao.create(new RoleUser(role.getIdRole(), idUser));

            connection.commit();
            return idUser;
        } catch (SQLException | RuntimeException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.setAutoCommit(oldAutoCommit);
        }
    }

    public boolean delete(UserSession session, long idUser) throws SQLException {
        requireAdmin(session);

        if (session.getUser().getIdUser() == idUser) {
            throw new IllegalArgumentException("Нельзя удалить текущего пользователя.");
        }

        if (appUserDao.findById(idUser).isEmpty()) {
            return false;
        }

        Connection connection = DatabaseConnection.getInstance().getConnection();
        boolean oldAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);

            Optional<Client> client = clientDao.findByUserId(idUser);
            if (client.isPresent()) {
                clientDao.deleteById(client.get().getIdClient());
            }

            boolean deleted = appUserDao.deleteById(idUser);
            connection.commit();
            return deleted;
        } catch (SQLException | RuntimeException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.setAutoCommit(oldAutoCommit);
        }
    }

    public boolean canManageUsers(UserSession session) {
        return session != null && session.hasRole(ADMIN_ROLE_NAME);
    }

    private void requireAdmin(UserSession session) {
        if (session == null) {
            throw new SecurityException("Пользователь не авторизован.");
        }

        if (!session.hasRole(ADMIN_ROLE_NAME)) {
            throw new SecurityException("Управлять пользователями может только администратор.");
        }
    }

    private void validateLogin(String login) {
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Логин не должен быть пустым.");
        }
    }

    private void validatePassword(String password) {
        if (!passwordValidator.isValid(password)) {
            throw new IllegalArgumentException(passwordValidator.getRequirementsText());
        }
    }

    private String normalizeRoleName(String roleName) {
        if (roleName == null || roleName.isBlank()) {
            throw new IllegalArgumentException("Укажите роль пользователя: ADMIN или CLIENT.");
        }

        String normalizedRoleName = roleName.trim().toUpperCase();
        if (!ADMIN_ROLE_NAME.equals(normalizedRoleName) && !CLIENT_ROLE_NAME.equals(normalizedRoleName)) {
            throw new IllegalArgumentException("Роль должна быть ADMIN или CLIENT.");
        }

        return normalizedRoleName;
    }
}
