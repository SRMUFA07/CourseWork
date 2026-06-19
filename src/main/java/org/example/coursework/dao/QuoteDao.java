package org.example.coursework.dao;

import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.Quote;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class QuoteDao {
    public List<Quote> findAll() throws SQLException {
        String sql = """
                SELECT id_quote, price, quote_date, quote_time
                FROM quotes
                ORDER BY quote_date, quote_time, id_quote
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<Quote> quotes = new ArrayList<>();
            while (resultSet.next()) {
                quotes.add(mapQuote(resultSet));
            }

            return quotes;
        }
    }

    public Optional<Quote> findById(long idQuote) throws SQLException {
        String sql = """
                SELECT id_quote, price, quote_date, quote_time
                FROM quotes
                WHERE id_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idQuote);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapQuote(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    public long create(Quote quote) throws SQLException {
        String sql = """
                INSERT INTO quotes (price, quote_date, quote_time)
                VALUES (?, ?, ?)
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillQuoteStatement(statement, quote);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long idQuote = generatedKeys.getLong(1);
                    quote.setIdQuote(idQuote);
                    return idQuote;
                }

                throw new SQLException("Не удалось создать котировку: идентификатор не получен.");
            }
        }
    }

    public boolean update(Quote quote) throws SQLException {
        String sql = """
                UPDATE quotes
                SET price = ?, quote_date = ?, quote_time = ?
                WHERE id_quote = ?
                """;

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            fillQuoteStatement(statement, quote);
            statement.setLong(4, quote.getIdQuote());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteById(long idQuote) throws SQLException {
        String sql = "DELETE FROM quotes WHERE id_quote = ?";

        Connection connection = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, idQuote);

            return statement.executeUpdate() > 0;
        }
    }

    private void fillQuoteStatement(PreparedStatement statement, Quote quote) throws SQLException {
        statement.setBigDecimal(1, quote.getPrice());
        statement.setDate(2, Date.valueOf(quote.getQuoteDate()));
        statement.setTime(3, Time.valueOf(quote.getQuoteTime()));
    }

    private Quote mapQuote(ResultSet resultSet) throws SQLException {
        return new Quote(
                resultSet.getLong("id_quote"),
                resultSet.getBigDecimal("price"),
                resultSet.getDate("quote_date").toLocalDate(),
                resultSet.getTime("quote_time").toLocalTime()
        );
    }
}
