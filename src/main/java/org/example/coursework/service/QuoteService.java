package org.example.coursework.service;

import org.example.coursework.dao.QuoteDao;
import org.example.coursework.model.Quote;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class QuoteService {
    private final QuoteDao quoteDao;

    public QuoteService() {
        this(new QuoteDao());
    }

    public QuoteService(QuoteDao quoteDao) {
        this.quoteDao = quoteDao;
    }

    public List<Quote> findAll(UserSession session) throws SQLException {
        requireAuthorized(session);
        return quoteDao.findAll();
    }

    public long create(UserSession session, Quote quote) throws SQLException {
        requireAdmin(session);
        validateQuote(quote);
        return quoteDao.create(quote);
    }

    public boolean update(UserSession session, Quote quote) throws SQLException {
        requireAdmin(session);
        validateQuote(quote);
        return quoteDao.update(quote);
    }

    public boolean delete(UserSession session, long idQuote) throws SQLException {
        requireAdmin(session);
        return quoteDao.deleteById(idQuote);
    }

    public boolean canManageQuotes(UserSession session) {
        return session != null && session.hasRole("ADMIN");
    }

    private void requireAuthorized(UserSession session) {
        if (session == null) {
            throw new SecurityException("Пользователь не авторизован.");
        }
    }

    private void requireAdmin(UserSession session) {
        requireAuthorized(session);
        if (!session.hasRole("ADMIN")) {
            throw new SecurityException("Управлять котировками может только администратор.");
        }
    }

    private void validateQuote(Quote quote) {
        if (quote.getPrice() == null || quote.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Цена котировки должна быть положительным числом.");
        }

        if (quote.getQuoteDate() == null || quote.getQuoteTime() == null) {
            throw new IllegalArgumentException("Укажите дату и время котировки.");
        }
    }
}
