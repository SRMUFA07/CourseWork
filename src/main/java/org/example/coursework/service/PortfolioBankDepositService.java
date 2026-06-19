package org.example.coursework.service;

import org.example.coursework.dao.ClientDao;
import org.example.coursework.dao.PortfolioBankDepositDao;
import org.example.coursework.dao.PortfolioDao;
import org.example.coursework.model.Client;
import org.example.coursework.model.Portfolio;
import org.example.coursework.model.PortfolioBankDeposit;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PortfolioBankDepositService {
    private final PortfolioBankDepositDao portfolioBankDepositDao;
    private final PortfolioDao portfolioDao;
    private final ClientDao clientDao;

    public PortfolioBankDepositService() {
        this(new PortfolioBankDepositDao(), new PortfolioDao(), new ClientDao());
    }

    public PortfolioBankDepositService(PortfolioBankDepositDao portfolioBankDepositDao,
                                       PortfolioDao portfolioDao,
                                       ClientDao clientDao) {
        this.portfolioBankDepositDao = portfolioBankDepositDao;
        this.portfolioDao = portfolioDao;
        this.clientDao = clientDao;
    }

    public List<PortfolioBankDeposit> findAvailablePortfolioBankDeposits(UserSession session) throws SQLException {
        requireAuthorized(session);

        if (session.hasRole("ADMIN")) {
            return portfolioBankDepositDao.findAll();
        }

        Optional<Client> client = clientDao.findByUserId(session.getUser().getIdUser());
        if (client.isEmpty()) {
            return List.of();
        }

        List<Portfolio> portfolios = portfolioDao.findByClientId(client.get().getIdClient());
        List<PortfolioBankDeposit> portfolioBankDeposits = new ArrayList<>();
        for (Portfolio portfolio : portfolios) {
            portfolioBankDeposits.addAll(portfolioBankDepositDao.findByPortfolioId(portfolio.getIdPortfolio()));
        }

        return portfolioBankDeposits;
    }

    public boolean create(UserSession session, PortfolioBankDeposit portfolioBankDeposit) throws SQLException {
        requireAdmin(session);
        validatePortfolioBankDeposit(portfolioBankDeposit);
        return portfolioBankDepositDao.create(portfolioBankDeposit);
    }

    public boolean update(UserSession session, PortfolioBankDeposit portfolioBankDeposit) throws SQLException {
        requireAdmin(session);
        validatePortfolioBankDeposit(portfolioBankDeposit);
        return portfolioBankDepositDao.update(portfolioBankDeposit);
    }

    public boolean delete(UserSession session, long idPortfolio, long idDeposit) throws SQLException {
        requireAdmin(session);
        return portfolioBankDepositDao.deleteById(idPortfolio, idDeposit);
    }

    public boolean canManagePortfolioBankDeposits(UserSession session) {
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
            throw new SecurityException("Управлять депозитами в портфелях может только администратор.");
        }
    }

    private void validatePortfolioBankDeposit(PortfolioBankDeposit portfolioBankDeposit) {
        if (portfolioBankDeposit.getIdPortfolio() <= 0) {
            throw new IllegalArgumentException("Идентификатор портфеля должен быть положительным числом.");
        }

        if (portfolioBankDeposit.getIdDeposit() <= 0) {
            throw new IllegalArgumentException("Идентификатор банковского депозита должен быть положительным числом.");
        }

        if (portfolioBankDeposit.getTermMonths() <= 0) {
            throw new IllegalArgumentException("Срок депозита должен быть положительным числом.");
        }

        BigDecimal interestRate = portfolioBankDeposit.getInterestRate();
        if (interestRate == null || interestRate.compareTo(BigDecimal.ZERO) < 0
                || interestRate.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Процентная ставка должна быть от 0 до 100.");
        }

        BigDecimal amount = portfolioBankDeposit.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма депозита должна быть положительным числом.");
        }
    }
}
