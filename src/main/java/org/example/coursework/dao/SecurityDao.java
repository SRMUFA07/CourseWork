package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.Security;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SecurityDao {
    public List<Security> findAll() throws SQLException {
        String sql = """
                SELECT id_security, name, type
                FROM securities
                ORDER BY id_security
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<Security> securities = new ArrayList<>();
            while (resultSet.next()) {
                securities.add(mapSecurity(resultSet));
            }

            return securities;
        }
    }

    public Optional<Security> findById(long idSecurity) throws SQLException {
        String sql = """
                SELECT id_security, name, type
                FROM securities
                WHERE id_security = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idSecurity);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapSecurity(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(Security security) throws SQLException {
        String sql = """
                INSERT INTO securities (name, type)
                VALUES (?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillSecurityStatement(statement, security);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idSecurity = generatedKeys.getLong(1);
                    security.setIdSecurity(idSecurity);
                    return idSecurity;
                }

                throw new SQLException("Не удалось создать ценную бумагу: идентификатор не получен.");
            }
        }
    }

    public boolean update(Security security) throws SQLException {
        String sql = """
                UPDATE securities
                SET name = ?, type = ?
                WHERE id_security = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillSecurityStatement(statement, security);
            statement.setLong(3, security.getIdSecurity());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idSecurity) throws SQLException {
        String sql = "DELETE FROM securities WHERE id_security = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idSecurity);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillSecurityStatement(PreparedStatement statement, Security security) throws SQLException {
        statement.setString(1, security.getName());
        statement.setString(2, security.getType());
    }

    private Security mapSecurity(ResultSet resultSet) throws SQLException {
        return new Security(
                resultSet.getLong("id_security"),
                resultSet.getString("name"),
                resultSet.getString("type")
        );
    }
}
