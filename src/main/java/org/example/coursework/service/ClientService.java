package org.example.coursework.service;

import org.example.coursework.dao.ClientDao;
import org.example.coursework.model.Client;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClientService {
    private static final String PHONE_PATTERN = "^\\+?[0-9]{10,15}$";

    private final ClientDao clientDao;

    public ClientService() {
        this(new ClientDao());
    }

    public ClientService(ClientDao clientDao) {
        this.clientDao = clientDao;
    }

    public List<Client> findAvailableClients(UserSession session) throws SQLException {
        requireAuthorized(session);

        if (session.hasRole("ADMIN")) {
            return clientDao.findAll();
        }

        Optional<Client> client = clientDao.findByUserId(session.getUser().getIdUser());
        return client.map(List::of).orElseGet(List::of);
    }

    public long create(UserSession session, Client client) throws SQLException {
        requireAdmin(session);
        validateClient(client);
        return clientDao.create(client);
    }

    public boolean update(UserSession session, Client client) throws SQLException {
        requireAdmin(session);
        validateClient(client);
        return clientDao.update(client);
    }

    public boolean delete(UserSession session, long idClient) throws SQLException {
        requireAdmin(session);
        return clientDao.deleteById(idClient);
    }

    public boolean canManageClients(UserSession session) {
        return session != null && session.hasRole("ADMIN");
    }

    private void requireAuthorized(UserSession session) {
        if (session == null) {
            throw new SecurityException("Пользователь не авторизован.");
        }
    }

    private void requireAdmin(UserSession session) {
        requireAuthorized(session);
        if (!session.hasRole("ADMIN")) {
            throw new SecurityException("Управлять клиентами может только администратор.");
        }
    }

    private void validateClient(Client client) {
        if (client.getIdUser() <= 0) {
            throw new IllegalArgumentException("Идентификатор пользователя должен быть положительным числом.");
        }

        if (isBlank(client.getName()) || isBlank(client.getOwnershipType())
                || isBlank(client.getAddress()) || isBlank(client.getPhone())) {
            throw new IllegalArgumentException("Заполните все поля клиента.");
        }

        if (!client.getPhone().trim().matches(PHONE_PATTERN)) {
            throw new IllegalArgumentException("Телефон должен содержать 10-15 цифр и может начинаться с '+'.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
