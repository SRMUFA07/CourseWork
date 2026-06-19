package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.BankDeposit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BankDepositDao {
    public List<BankDeposit> findAll() throws SQLException {
        String sql = """
                SELECT id_deposit, name
                FROM bank_deposits
                ORDER BY id_deposit
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<BankDeposit> bankDeposits = new ArrayList<>();
            while (resultSet.next()) {
                bankDeposits.add(mapBankDeposit(resultSet));
            }

            return bankDeposits;
        }
    }

    public Optional<BankDeposit> findById(long idDeposit) throws SQLException {
        String sql = """
                SELECT id_deposit, name
                FROM bank_deposits
                WHERE id_deposit = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idDeposit);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapBankDeposit(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(BankDeposit bankDeposit) throws SQLException {
        String sql = """
                INSERT INTO bank_deposits (name)
                VALUES (?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillBankDepositStatement(statement, bankDeposit);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idDeposit = generatedKeys.getLong(1);
                    bankDeposit.setIdDeposit(idDeposit);
                    return idDeposit;
                }

                throw new SQLException("Не удалось создать банковский депозит: идентификатор не получен.");
            }
        }
    }

    public boolean update(BankDeposit bankDeposit) throws SQLException {
        String sql = """
                UPDATE bank_deposits
                SET name = ?
                WHERE id_deposit = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillBankDepositStatement(statement, bankDeposit);
            statement.setLong(2, bankDeposit.getIdDeposit());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idDeposit) throws SQLException {
        String sql = "DELETE FROM bank_deposits WHERE id_deposit = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idDeposit);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillBankDepositStatement(PreparedStatement statement, BankDeposit bankDeposit) throws SQLException {
        statement.setString(1, bankDeposit.getName());
    }

    private BankDeposit mapBankDeposit(ResultSet resultSet) throws SQLException {
        return new BankDeposit(
                resultSet.getLong("id_deposit"),
                resultSet.getString("name")
        );
    }
}
