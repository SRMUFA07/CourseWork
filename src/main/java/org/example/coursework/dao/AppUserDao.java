package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.AppUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class AppUserDao {
    public Optional<AppUser> findById(long idUser) throws SQLException {
        String sql = "SELECT id_user, login, password FROM app_user WHERE id_user = ?";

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
        String sql = "SELECT id_user, login, password FROM app_user WHERE login = ?";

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
        String sql = "INSERT INTO app_user (login, password) VALUES (?, ?)";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, appUser.getLogin());
            statement.setString(2, appUser.getPassword());
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idUser = generatedKeys.getLong(1);
                    appUser.setIdUser(idUser);
                    return idUser;
                }

                throw new SQLException("Creating app_user failed, no ID obtained.");
            }
        }
    }

    public boolean updatePassword(long idUser, String password) throws SQLException {
        String sql = "UPDATE app_user SET password = ? WHERE id_user = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, password);
            statement.setLong(2, idUser);

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idUser) throws SQLException {
        String sql = "DELETE FROM app_user WHERE id_user = ?";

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
                resultSet.getString("password")
        );
    }
}
