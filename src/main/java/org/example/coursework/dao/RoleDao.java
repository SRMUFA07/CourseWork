package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.Role;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RoleDao {
    public Optional<Role> findByName(String name) throws SQLException {
        String sql = "SELECT id_role, name FROM roles WHERE name = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRole(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public List<Role> findByUserId(long idUser) throws SQLException {
        String sql = """
                SELECT r.id_role, r.name
                FROM roles r
                JOIN roles_users ru ON ru.id_role = r.id_role
                WHERE ru.id_user = ?
                ORDER BY r.name
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idUser);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Role> roles = new ArrayList<>();
                while (resultSet.next()) {
                    roles.add(mapRole(resultSet));
                }

                return roles;
            }
        }
    }

    private Role mapRole(ResultSet resultSet) throws SQLException {
        return new Role(
                resultSet.getLong("id_role"),
                resultSet.getString("name")
        );
    }
}
