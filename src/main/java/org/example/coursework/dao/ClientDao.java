package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClientDao {
    public List<Client> findAll() throws SQLException {
        String sql = """
                SELECT id_client, id_user, name, ownership_type, address, phone
                FROM clients
                ORDER BY id_client
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<Client> clients = new ArrayList<>();
            while (resultSet.next()) {
                clients.add(mapClient(resultSet));
            }

            return clients;
        }
    }

    public Optional<Client> findById(long idClient) throws SQLException {
        String sql = """
                SELECT id_client, id_user, name, ownership_type, address, phone
                FROM clients
                WHERE id_client = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idClient);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapClient(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public Optional<Client> findByUserId(long idUser) throws SQLException {
        String sql = """
                SELECT id_client, id_user, name, ownership_type, address, phone
                FROM clients
                WHERE id_user = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idUser);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapClient(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public Optional<Client> findByPhone(String phone) throws SQLException {
        String sql = """
                SELECT id_client, id_user, name, ownership_type, address, phone
                FROM clients
                WHERE phone = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, phone);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapClient(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public Optional<Client> findByNameAndAddress(String name, String address) throws SQLException {
        String sql = """
                SELECT id_client, id_user, name, ownership_type, address, phone
                FROM clients
                WHERE name = ? AND address = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, address);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapClient(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(Client client) throws SQLException {
        String sql = """
                INSERT INTO clients (id_user, name, ownership_type, address, phone)
                VALUES (?, ?, ?, ?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillClientStatement(statement, client);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idClient = generatedKeys.getLong(1);
                    client.setIdClient(idClient);
                    return idClient;
                }

                throw new SQLException("Не удалось создать клиента: идентификатор не получен.");
            }
        }
    }

    public boolean update(Client client) throws SQLException {
        String sql = """
                UPDATE clients
                SET id_user = ?, name = ?, ownership_type = ?, address = ?, phone = ?
                WHERE id_client = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillClientStatement(statement, client);
            statement.setLong(6, client.getIdClient());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idClient) throws SQLException {
        String sql = "DELETE FROM clients WHERE id_client = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idClient);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillClientStatement(PreparedStatement statement, Client client) throws SQLException {
        statement.setLong(1, client.getIdUser());
        statement.setString(2, client.getName());
        statement.setString(3, client.getOwnershipType());
        statement.setString(4, client.getAddress());
        statement.setString(5, client.getPhone());
    }

    private Client mapClient(ResultSet resultSet) throws SQLException {
        return new Client(
                resultSet.getLong("id_client"),
                resultSet.getLong("id_user"),
                resultSet.getString("name"),
                resultSet.getString("ownership_type"),
                resultSet.getString("address"),
                resultSet.getString("phone")
        );
    }
}
