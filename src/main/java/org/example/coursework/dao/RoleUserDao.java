package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.RoleUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RoleUserDao {
    public void create(RoleUser roleUser) throws SQLException {
        String sql = "INSERT INTO roles_users (id_role, id_user) VALUES (?, ?)";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, roleUser.getIdRole());
            statement.setLong(2, roleUser.getIdUser());
            statement.executeUpdate();
        }
    }

    public boolean delete(RoleUser roleUser) throws SQLException {
        String sql = "DELETE FROM roles_users WHERE id_role = ? AND id_user = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, roleUser.getIdRole());
            statement.setLong(2, roleUser.getIdUser());

            return statement.executeUpdate() > 0;
        }
    }
}
