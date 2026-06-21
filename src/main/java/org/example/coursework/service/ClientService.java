package org.example.coursework.service;

import org.example.coursework.dao.AppUserDao;
import org.example.coursework.dao.ClientDao;
import org.example.coursework.model.Client;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClientService {
    private static final String PHONE_PATTERN = "^\\+?[0-9]{10,15}$";

    private final AppUserDao appUserDao;
    private final ClientDao clientDao;

    public ClientService() {
        this(new AppUserDao(), new ClientDao());
    }

    public ClientService(AppUserDao appUserDao, ClientDao clientDao) {
        this.appUserDao = appUserDao;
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
        validateClientRelations(client, 0);
        return clientDao.create(client);
    }

    public boolean update(UserSession session, Client client) throws SQLException {
        requireAdmin(session);
        validateClient(client);
        validateClientRelations(client, client.getIdClient());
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

        client.setName(client.getName().trim());
        client.setOwnershipType(client.getOwnershipType().trim());
        client.setAddress(client.getAddress().trim());
        client.setPhone(client.getPhone().trim());
    }

    private void validateClientRelations(Client client, long currentClientId) throws SQLException {
        if (appUserDao.findById(client.getIdUser()).isEmpty()) {
            throw new IllegalArgumentException("Пользователь с таким идентификатором не найден.");
        }

        Optional<Client> clientByUser = clientDao.findByUserId(client.getIdUser());
        if (clientByUser.isPresent() && clientByUser.get().getIdClient() != currentClientId) {
            throw new IllegalArgumentException("У этого пользователя уже есть карточка клиента.");
        }

        Optional<Client> clientByPhone = clientDao.findByPhone(client.getPhone());
        if (clientByPhone.isPresent() && clientByPhone.get().getIdClient() != currentClientId) {
            throw new IllegalArgumentException("Клиент с таким телефоном уже существует.");
        }

        Optional<Client> clientByNameAndAddress = clientDao.findByNameAndAddress(client.getName(), client.getAddress());
        if (clientByNameAndAddress.isPresent() && clientByNameAndAddress.get().getIdClient() != currentClientId) {
            throw new IllegalArgumentException("Клиент с таким названием и адресом уже существует.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
