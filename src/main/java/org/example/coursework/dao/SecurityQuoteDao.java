package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.SecurityQuote;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SecurityQuoteDao {
    public List<SecurityQuote> findAll() throws SQLException {
        String sql = """
                SELECT id_security_quote, id_quote, id_security
                FROM securities_quotes
                ORDER BY id_security_quote
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<SecurityQuote> securityQuotes = new ArrayList<>();
            while (resultSet.next()) {
                securityQuotes.add(mapSecurityQuote(resultSet));
            }

            return securityQuotes;
        }
    }

    public Optional<SecurityQuote> findById(long idSecurityQuote) throws SQLException {
        String sql = """
                SELECT id_security_quote, id_quote, id_security
                FROM securities_quotes
                WHERE id_security_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idSecurityQuote);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapSecurityQuote(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(SecurityQuote securityQuote) throws SQLException {
        String sql = """
                INSERT INTO securities_quotes (id_quote, id_security)
                VALUES (?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillSecurityQuoteStatement(statement, securityQuote);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idSecurityQuote = generatedKeys.getLong(1);
                    securityQuote.setIdSecurityQuote(idSecurityQuote);
                    return idSecurityQuote;
                }

                throw new SQLException("Не удалось создать связь ценной бумаги и котировки: идентификатор не получен.");
            }
        }
    }

    public boolean update(SecurityQuote securityQuote) throws SQLException {
        String sql = """
                UPDATE securities_quotes
                SET id_quote = ?, id_security = ?
                WHERE id_security_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillSecurityQuoteStatement(statement, securityQuote);
            statement.setLong(3, securityQuote.getIdSecurityQuote());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idSecurityQuote) throws SQLException {
        String sql = "DELETE FROM securities_quotes WHERE id_security_quote = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idSecurityQuote);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillSecurityQuoteStatement(PreparedStatement statement, SecurityQuote securityQuote) throws SQLException {
        statement.setLong(1, securityQuote.getIdQuote());
        statement.setLong(2, securityQuote.getIdSecurity());
    }

    private SecurityQuote mapSecurityQuote(ResultSet resultSet) throws SQLException {
        return new SecurityQuote(
                resultSet.getLong("id_security_quote"),
                resultSet.getLong("id_quote"),
                resultSet.getLong("id_security")
        );
    }
}
