package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.PortfolioSecurityQuote;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PortfolioSecurityQuoteDao {
    public List<PortfolioSecurityQuote> findAll() throws SQLException {
        String sql = """
                SELECT id_portfolio, id_security_quote, quantity
                FROM portfolios_securities_quotes
                ORDER BY id_portfolio, id_security_quote
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<PortfolioSecurityQuote> portfolioSecurityQuotes = new ArrayList<>();
            while (resultSet.next()) {
                portfolioSecurityQuotes.add(mapPortfolioSecurityQuote(resultSet));
            }

            return portfolioSecurityQuotes;
        }
    }

    public List<PortfolioSecurityQuote> findByPortfolioId(long idPortfolio) throws SQLException {
        String sql = """
                SELECT id_portfolio, id_security_quote, quantity
                FROM portfolios_securities_quotes
                WHERE id_portfolio = ?
                ORDER BY id_security_quote
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<PortfolioSecurityQuote> portfolioSecurityQuotes = new ArrayList<>();
                while (resultSet.next()) {
                    portfolioSecurityQuotes.add(mapPortfolioSecurityQuote(resultSet));
                }

                return portfolioSecurityQuotes;
            }
        }
    }

    public Optional<PortfolioSecurityQuote> findById(long idPortfolio, long idSecurityQuote) throws SQLException {
        String sql = """
                SELECT id_portfolio, id_security_quote, quantity
                FROM portfolios_securities_quotes
                WHERE id_portfolio = ? AND id_security_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);
            statement.setLong(2, idSecurityQuote);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapPortfolioSecurityQuote(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public boolean create(PortfolioSecurityQuote portfolioSecurityQuote) throws SQLException {
        String sql = """
                INSERT INTO portfolios_securities_quotes (id_portfolio, id_security_quote, quantity)
                VALUES (?, ?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillPortfolioSecurityQuoteStatement(statement, portfolioSecurityQuote);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean update(PortfolioSecurityQuote portfolioSecurityQuote) throws SQLException {
        String sql = """
                UPDATE portfolios_securities_quotes
                SET quantity = ?
                WHERE id_portfolio = ? AND id_security_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, portfolioSecurityQuote.getQuantity());
            statement.setLong(2, portfolioSecurityQuote.getIdPortfolio());
            statement.setLong(3, portfolioSecurityQuote.getIdSecurityQuote());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idPortfolio, long idSecurityQuote) throws SQLException {
        String sql = """
                DELETE FROM portfolios_securities_quotes
                WHERE id_portfolio = ? AND id_security_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idPortfolio);
            statement.setLong(2, idSecurityQuote);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillPortfolioSecurityQuoteStatement(PreparedStatement statement,
                                                     PortfolioSecurityQuote portfolioSecurityQuote) throws SQLException {
        statement.setLong(1, portfolioSecurityQuote.getIdPortfolio());
        statement.setLong(2, portfolioSecurityQuote.getIdSecurityQuote());
        statement.setInt(3, portfolioSecurityQuote.getQuantity());
    }

    private PortfolioSecurityQuote mapPortfolioSecurityQuote(ResultSet resultSet) throws SQLException {
        return new PortfolioSecurityQuote(
                resultSet.getLong("id_portfolio"),
                resultSet.getLong("id_security_quote"),
                resultSet.getInt("quantity")
        );
    }
}
