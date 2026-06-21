package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.AppUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppUserDao {
    public List<AppUser> findAll() throws SQLException {
        String sql = "SELECT id_user, login, password_hash FROM users ORDER BY id_user";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<AppUser> users = new ArrayList<>();
            while (resultSet.next()) {
                users.add(mapAppUser(resultSet));
            }

            return users;
        }
    }

    public Optional<AppUser> findById(long idUser) throws SQLException {
        String sql = "SELECT id_user, login, password_hash FROM users WHERE id_user = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idUser);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapAppUser(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public Optional<AppUser> findByLogin(String login) throws SQLException {
        String sql = "SELECT id_user, login, password_hash FROM users WHERE login = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, login);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapAppUser(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(AppUser appUser) throws SQLException {
        String sql = "INSERT INTO users (login, password_hash) VALUES (?, ?)";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, appUser.getLogin());
            statement.setString(2, appUser.getPasswordHash());
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idUser = generatedKeys.getLong(1);
                    appUser.setIdUser(idUser);
                    return idUser;
                }

                throw new SQLException("Не удалось создать пользователя: идентификатор не получен.");
            }
        }
    }

    public boolean updatePasswordHash(long idUser, String passwordHash) throws SQLException {
        String sql = "UPDATE users SET password_hash = ? WHERE id_user = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, passwordHash);
            statement.setLong(2, idUser);

            return statement.executeUpdate() > 0;
        }
    }

    public boolean updateLogin(long idUser, String login) throws SQLException {
        String sql = "UPDATE users SET login = ? WHERE id_user = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, login);
            statement.setLong(2, idUser);

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idUser) throws SQLException {
        String sql = "DELETE FROM users WHERE id_user = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idUser);

            return statement.executeUpdate() > 0;
        }
    }

    private AppUser mapAppUser(ResultSet resultSet) throws SQLException {
        return new AppUser(
                resultSet.getLong("id_user"),
                resultSet.getString("login"),
                resultSet.getString("password_hash")
        );
    }
}
