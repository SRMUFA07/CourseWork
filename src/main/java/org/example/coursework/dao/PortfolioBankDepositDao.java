package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.PortfolioBankDeposit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PortfolioBankDepositDao {
    public List<PortfolioBankDeposit> findAll() throws SQLException {
        String sql = """
                SELECT id_portfolio, id_deposit, term_months, interest_rate, amount
                FROM portfolios_bank_deposits
                ORDER BY id_portfolio, id_deposit
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<PortfolioBankDeposit> portfolioBankDeposits = new ArrayList<>();
            while (resultSet.next()) {
                portfolioBankDeposits.add(mapPortfolioBankDeposit(resultSet));
            }

            return portfolioBankDeposits;
        }
    }

    public List<PortfolioBankDeposit> findByPortfolioId(long idPortfolio) throws SQLException {
        String sql = """
                SELECT id_portfolio, id_deposit, term_months, interest_rate, amount
                FROM portfolios_bank_deposits
                WHERE id_portfolio = ?
                ORDER BY id_deposit
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<PortfolioBankDeposit> portfolioBankDeposits = new ArrayList<>();
                while (resultSet.next()) {
                    portfolioBankDeposits.add(mapPortfolioBankDeposit(resultSet));
                }

                return portfolioBankDeposits;
            }
        }
    }

    public Optional<PortfolioBankDeposit> findById(long idPortfolio, long idDeposit) throws SQLException {
        String sql = """
                SELECT id_portfolio, id_deposit, term_months, interest_rate, amount
                FROM portfolios_bank_deposits
                WHERE id_portfolio = ? AND id_deposit = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);
            statement.setLong(2, idDeposit);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapPortfolioBankDeposit(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public boolean create(PortfolioBankDeposit portfolioBankDeposit) throws SQLException {
        String sql = """
                INSERT INTO portfolios_bank_deposits (id_portfolio, id_deposit, term_months, interest_rate, amount)
                VALUES (?, ?, ?, ?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillPortfolioBankDepositStatement(statement, portfolioBankDeposit);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean update(PortfolioBankDeposit portfolioBankDeposit) throws SQLException {
        String sql = """
                UPDATE portfolios_bank_deposits
                SET term_months = ?, interest_rate = ?, amount = ?
                WHERE id_portfolio = ? AND id_deposit = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, portfolioBankDeposit.getTermMonths());
            statement.setBigDecimal(2, portfolioBankDeposit.getInterestRate());
            statement.setBigDecimal(3, portfolioBankDeposit.getAmount());
            statement.setLong(4, portfolioBankDeposit.getIdPortfolio());
            statement.setLong(5, portfolioBankDeposit.getIdDeposit());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idPortfolio, long idDeposit) throws SQLException {
        String sql = """
                DELETE FROM portfolios_bank_deposits
                WHERE id_portfolio = ? AND id_deposit = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);
            statement.setLong(2, idDeposit);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillPortfolioBankDepositStatement(PreparedStatement statement,
                                                   PortfolioBankDeposit portfolioBankDeposit) throws SQLException {
        statement.setLong(1, portfolioBankDeposit.getIdPortfolio());
        statement.setLong(2, portfolioBankDeposit.getIdDeposit());
        statement.setInt(3, portfolioBankDeposit.getTermMonths());
        statement.setBigDecimal(4, portfolioBankDeposit.getInterestRate());
        statement.setBigDecimal(5, portfolioBankDeposit.getAmount());
    }

    private PortfolioBankDeposit mapPortfolioBankDeposit(ResultSet resultSet) throws SQLException {
        return new PortfolioBankDeposit(
                resultSet.getLong("id_portfolio"),
                resultSet.getLong("id_deposit"),
                resultSet.getInt("term_months"),
                resultSet.getBigDecimal("interest_rate"),
                resultSet.getBigDecimal("amount")
        );
    }
}
