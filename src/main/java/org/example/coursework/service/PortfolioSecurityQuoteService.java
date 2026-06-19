package org.example.coursework.service;

import org.example.coursework.dao.ClientDao;
import org.example.coursework.dao.PortfolioDao;
import org.example.coursework.dao.PortfolioSecurityQuoteDao;
import org.example.coursework.model.Client;
import org.example.coursework.model.Portfolio;
import org.example.coursework.model.PortfolioSecurityQuote;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PortfolioSecurityQuoteService {
    private final PortfolioSecurityQuoteDao portfolioSecurityQuoteDao;
    private final PortfolioDao portfolioDao;
    private final ClientDao clientDao;

    public PortfolioSecurityQuoteService() {
        this(new PortfolioSecurityQuoteDao(), new PortfolioDao(), new ClientDao());
    }

    public PortfolioSecurityQuoteService(PortfolioSecurityQuoteDao portfolioSecurityQuoteDao,
                                         PortfolioDao portfolioDao,
                                         ClientDao clientDao) {
        this.portfolioSecurityQuoteDao = portfolioSecurityQuoteDao;
        this.portfolioDao = portfolioDao;
        this.clientDao = clientDao;
    }

    public List<PortfolioSecurityQuote> findAvailablePortfolioSecurityQuotes(UserSession session) throws SQLException {
        requireAuthorized(session);

        if (session.hasRole("ADMIN")) {
            return portfolioSecurityQuoteDao.findAll();
        }

        Optional<Client> client = clientDao.findByUserId(session.getUser().getIdUser());
        if (client.isEmpty()) {
            return List.of();
        }

        List<Portfolio> portfolios = portfolioDao.findByClientId(client.get().getIdClient());
        List<PortfolioSecurityQuote> portfolioSecurityQuotes = new ArrayList<>();
        for (Portfolio portfolio : portfolios) {
            portfolioSecurityQuotes.addAll(portfolioSecurityQuoteDao.findByPortfolioId(portfolio.getIdPortfolio()));
        }

        return portfolioSecurityQuotes;
    }

    public boolean create(UserSession session, PortfolioSecurityQuote portfolioSecurityQuote) throws SQLException {
        requireAdmin(session);
        validatePortfolioSecurityQuote(portfolioSecurityQuote);
        return portfolioSecurityQuoteDao.create(portfolioSecurityQuote);
    }

    public boolean update(UserSession session, PortfolioSecurityQuote portfolioSecurityQuote) throws SQLException {
        requireAdmin(session);
        validatePortfolioSecurityQuote(portfolioSecurityQuote);
        return portfolioSecurityQuoteDao.update(portfolioSecurityQuote);
    }

    public boolean delete(UserSession session, long idPortfolio, long idSecurityQuote) throws SQLException {
        requireAdmin(session);
        return portfolioSecurityQuoteDao.deleteById(idPortfolio, idSecurityQuote);
    }

    public boolean canManagePortfolioSecurityQuotes(UserSession session) {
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
            throw new SecurityException("Управлять ценными бумагами в портфелях может только администратор.");
        }
    }

    private void validatePortfolioSecurityQuote(PortfolioSecurityQuote portfolioSecurityQuote) {
        if (portfolioSecurityQuote.getIdPortfolio() <= 0) {
            throw new IllegalArgumentException("Идентификатор портфеля должен быть положительным числом.");
        }

        if (portfolioSecurityQuote.getIdSecurityQuote() <= 0) {
            throw new IllegalArgumentException("Идентификатор связи ценной бумаги и котировки должен быть положительным числом.");
        }

        if (portfolioSecurityQuote.getQuantity() <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным числом.");
        }
    }
}
