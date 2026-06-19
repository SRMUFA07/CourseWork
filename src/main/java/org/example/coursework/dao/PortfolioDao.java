package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.Portfolio;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PortfolioDao {
    public List<Portfolio> findAll() throws SQLException {
        String sql = """
                SELECT id_portfolio, id_client, formation_date
                FROM portfolios
                ORDER BY id_portfolio
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<Portfolio> portfolios = new ArrayList<>();
            while (resultSet.next()) {
                portfolios.add(mapPortfolio(resultSet));
            }

            return portfolios;
        }
    }

    public List<Portfolio> findByClientId(long idClient) throws SQLException {
        String sql = """
                SELECT id_portfolio, id_client, formation_date
                FROM portfolios
                WHERE id_client = ?
                ORDER BY id_portfolio
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idClient);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Portfolio> portfolios = new ArrayList<>();
                while (resultSet.next()) {
                    portfolios.add(mapPortfolio(resultSet));
                }

                return portfolios;
            }
        }
    }

    public Optional<Portfolio> findById(long idPortfolio) throws SQLException {
        String sql = """
                SELECT id_portfolio, id_client, formation_date
                FROM portfolios
                WHERE id_portfolio = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapPortfolio(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(Portfolio portfolio) throws SQLException {
        String sql = """
                INSERT INTO portfolios (id_client, formation_date)
                VALUES (?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillPortfolioStatement(statement, portfolio);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idPortfolio = generatedKeys.getLong(1);
                    portfolio.setIdPortfolio(idPortfolio);
                    return idPortfolio;
                }

                throw new SQLException("Не удалось создать портфель: идентификатор не получен.");
            }
        }
    }

    public boolean update(Portfolio portfolio) throws SQLException {
        String sql = """
                UPDATE portfolios
                SET id_client = ?, formation_date = ?
                WHERE id_portfolio = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillPortfolioStatement(statement, portfolio);
            statement.setLong(3, portfolio.getIdPortfolio());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idPortfolio) throws SQLException {
        String sql = "DELETE FROM portfolios WHERE id_portfolio = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillPortfolioStatement(PreparedStatement statement, Portfolio portfolio) throws SQLException {
        statement.setLong(1, portfolio.getIdClient());
        statement.setDate(2, Date.valueOf(portfolio.getFormationDate()));
    }

    private Portfolio mapPortfolio(ResultSet resultSet) throws SQLException {
        return new Portfolio(
                resultSet.getLong("id_portfolio"),
                resultSet.getLong("id_client"),
                resultSet.getDate("formation_date").toLocalDate()
        );
    }
}
