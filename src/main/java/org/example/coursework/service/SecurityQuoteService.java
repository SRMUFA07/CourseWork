package org.example.coursework.service;

import org.example.coursework.dao.SecurityQuoteDao;
import org.example.coursework.model.SecurityQuote;

import java.sql.SQLException;
import java.util.List;

public class SecurityQuoteService {
    private final SecurityQuoteDao securityQuoteDao;

    public SecurityQuoteService() {
        this(new SecurityQuoteDao());
    }

    public SecurityQuoteService(SecurityQuoteDao securityQuoteDao) {
        this.securityQuoteDao = securityQuoteDao;
    }

    public List<SecurityQuote> findAll(UserSession session) throws SQLException {
        requireAuthorized(session);
        return securityQuoteDao.findAll();
    }

    public long create(UserSession session, SecurityQuote securityQuote) throws SQLException {
        requireAdmin(session);
        validateSecurityQuote(securityQuote);
        return securityQuoteDao.create(securityQuote);
    }

    public boolean update(UserSession session, SecurityQuote securityQuote) throws SQLException {
        requireAdmin(session);
        validateSecurityQuote(securityQuote);
        return securityQuoteDao.update(securityQuote);
    }

    public boolean delete(UserSession session, long idSecurityQuote) throws SQLException {
        requireAdmin(session);
        return securityQuoteDao.deleteById(idSecurityQuote);
    }

    public boolean canManageSecurityQuotes(UserSession session) {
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
            throw new SecurityException("Управлять связями ценных бумаг и котировок может только администратор.");
        }
    }

    private void validateSecurityQuote(SecurityQuote securityQuote) {
        if (securityQuote.getIdQuote() <= 0) {
            throw new IllegalArgumentException("Идентификатор котировки должен быть положительным числом.");
        }

        if (securityQuote.getIdSecurity() <= 0) {
            throw new IllegalArgumentException("Идентификатор ценной бумаги должен быть положительным числом.");
        }
    }
}
