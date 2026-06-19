package org.example.coursework.service;

import org.example.coursework.dao.ClientDao;
import org.example.coursework.dao.PortfolioDao;
import org.example.coursework.model.Client;
import org.example.coursework.model.Portfolio;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PortfolioService {
    private final PortfolioDao portfolioDao;
    private final ClientDao clientDao;

    public PortfolioService() {
        this(new PortfolioDao(), new ClientDao());
    }

    public PortfolioService(PortfolioDao portfolioDao, ClientDao clientDao) {
        this.portfolioDao = portfolioDao;
        this.clientDao = clientDao;
    }

    public List<Portfolio> findAvailablePortfolios(UserSession session) throws SQLException {
        requireAuthorized(session);

        if (session.hasRole("ADMIN")) {
            return portfolioDao.findAll();
        }

        Optional<Client> client = clientDao.findByUserId(session.getUser().getIdUser());
        if (client.isEmpty()) {
            return List.of();
        }

        return portfolioDao.findByClientId(client.get().getIdClient());
    }

    public long create(UserSession session, Portfolio portfolio) throws SQLException {
        requireAdmin(session);
        validatePortfolio(portfolio);
        return portfolioDao.create(portfolio);
    }

    public boolean update(UserSession session, Portfolio portfolio) throws SQLException {
        requireAdmin(session);
        validatePortfolio(portfolio);
        return portfolioDao.update(portfolio);
    }

    public boolean delete(UserSession session, long idPortfolio) throws SQLException {
        requireAdmin(session);
        return portfolioDao.deleteById(idPortfolio);
    }

    public boolean canManagePortfolios(UserSession session) {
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
            throw new SecurityException("Управлять портфелями может только администратор.");
        }
    }

    private void validatePortfolio(Portfolio portfolio) {
        if (portfolio.getIdClient() <= 0) {
            throw new IllegalArgumentException("Идентификатор клиента должен быть положительным числом.");
        }

        if (portfolio.getFormationDate() == null) {
            throw new IllegalArgumentException("Укажите дату формирования портфеля.");
        }
    }
}
