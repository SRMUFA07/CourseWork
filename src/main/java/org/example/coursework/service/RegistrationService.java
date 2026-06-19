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

import java.sql.Connection;
import java.sql.SQLException;

public class RegistrationService {
    private static final String CLIENT_ROLE_NAME = "CLIENT";
    private static final String PHONE_PATTERN = "^\\+?[0-9]{10,15}$";

    private final AppUserDao appUserDao;
    private final RoleDao roleDao;
    private final RoleUserDao roleUserDao;
    private final ClientDao clientDao;
    private final PasswordValidator passwordValidator;
    private final PasswordHashService passwordHashService;

    public RegistrationService() {
        this(new AppUserDao(), new RoleDao(), new RoleUserDao(), new ClientDao(),
                new PasswordValidator(), new PasswordHashService());
    }

    public RegistrationService(AppUserDao appUserDao, RoleDao roleDao, RoleUserDao roleUserDao,
                               ClientDao clientDao, PasswordValidator passwordValidator,
                               PasswordHashService passwordHashService) {
        this.appUserDao = appUserDao;
        this.roleDao = roleDao;
        this.roleUserDao = roleUserDao;
        this.clientDao = clientDao;
        this.passwordValidator = passwordValidator;
        this.passwordHashService = passwordHashService;
    }

    public long registerClient(String login, String password, String name,
                               String ownershipType, String address, String phone) throws SQLException {
        validateLogin(login);
        validatePassword(password);
        validateClientFields(name, ownershipType, address, phone);

        Connection connection = DatabaseConnection.getInstance().getConnection();
        boolean oldAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);

            AppUser appUser = new AppUser(0, login.trim(), passwordHashService.hash(password));
            long idUser = appUserDao.create(appUser);

            Role clientRole = roleDao.findByName(CLIENT_ROLE_NAME)
                    .orElseThrow(() -> new SQLException("Роль клиента не найдена."));
            roleUserDao.create(new RoleUser(clientRole.getIdRole(), idUser));

            Client client = new Client(0, idUser, name.trim(), ownershipType.trim(), address.trim(), phone.trim());
            clientDao.create(client);

            connection.commit();
            return idUser;
        } catch (SQLException | RuntimeException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.setAutoCommit(oldAutoCommit);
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

    private void validateClientFields(String name, String ownershipType, String address, String phone) {
        if (isBlank(name) || isBlank(ownershipType) || isBlank(address) || isBlank(phone)) {
            throw new IllegalArgumentException("Заполните все данные клиента.");
        }

        if (!phone.trim().matches(PHONE_PATTERN)) {
            throw new IllegalArgumentException("Телефон должен содержать 10-15 цифр и может начинаться с '+'.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
