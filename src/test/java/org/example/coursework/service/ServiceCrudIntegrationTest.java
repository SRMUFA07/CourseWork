package org.example.coursework.service;

import org.example.coursework.dao.AppUserDao;
import org.example.coursework.database.DatabaseConnection;
import org.example.coursework.model.AppUser;
import org.example.coursework.model.BankDeposit;
import org.example.coursework.model.Client;
import org.example.coursework.model.Portfolio;
import org.example.coursework.model.PortfolioBankDeposit;
import org.example.coursework.model.PortfolioSecurityQuote;
import org.example.coursework.model.Quote;
import org.example.coursework.model.Role;
import org.example.coursework.model.Security;
import org.example.coursework.model.SecurityQuote;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ServiceCrudIntegrationTest {
    private final AppUserDao appUserDao = new AppUserDao();
    private final PasswordHashService passwordHashService = new PasswordHashService();
    private final ClientService clientService = new ClientService();
    private final SecurityService securityService = new SecurityService();
    private final QuoteService quoteService = new QuoteService();
    private final SecurityQuoteService securityQuoteService = new SecurityQuoteService();
    private final BankDepositService bankDepositService = new BankDepositService();
    private final PortfolioService portfolioService = new PortfolioService();
    private final PortfolioBankDepositService portfolioBankDepositService = new PortfolioBankDepositService();
    private final PortfolioSecurityQuoteService portfolioSecurityQuoteService = new PortfolioSecurityQuoteService();
    private final UserAccountService userAccountService = new UserAccountService();

    private Connection connection;
    private boolean oldAutoCommit;

    @BeforeEach
    void beginTransaction() throws SQLException {
        Assumptions.assumeTrue(Boolean.getBoolean("coursework.integration"),
                "Integration tests require -Dcoursework.integration=true and local MySQL database.");

        connection = DatabaseConnection.getInstance().getConnection();
        oldAutoCommit = connection.getAutoCommit();
        connection.setAutoCommit(false);
    }

    @AfterEach
    void rollbackTransaction() throws SQLException {
        if (connection != null) {
            connection.rollback();
            connection.setAutoCommit(oldAutoCommit);
        }
    }

    @Test
    void adminCrudAndClientVisibilityWorkInsideRollbackTransaction() throws SQLException {
        UserSession adminSession = new UserSession(
                new AppUser(1, "integration_admin", "unused"),
                List.of(new Role(1, "ADMIN"))
        );

        long uniqueSuffix = System.nanoTime();
        String login = "integration_client_" + uniqueSuffix;
        String passwordHash = passwordHashService.hash("SmokePass1!");
        AppUser appUser = new AppUser(0, login, passwordHash);
        long idUser = appUserDao.create(appUser);
        UserSession clientSession = new UserSession(
                new AppUser(idUser, login, passwordHash),
                List.of(new Role(2, "CLIENT"))
        );

        String initialPhone = "+798" + String.format("%08d", uniqueSuffix % 100_000_000L);
        String updatedPhone = "+797" + String.format("%08d", uniqueSuffix % 100_000_000L);
        Client client = new Client(0, idUser, "Integration Client", "ООО", "Test address", initialPhone);
        long idClient = clientService.create(adminSession, client);
        client.setName("Integration Client Updated");
        client.setPhone(updatedPhone);
        assertTrue(clientService.update(adminSession, client));

        Security security = new Security(0, "Integration Security", "Акция");
        long idSecurity = securityService.create(adminSession, security);
        security.setName("Integration Security Updated");
        assertTrue(securityService.update(adminSession, security));

        Quote quote = new Quote(0, new BigDecimal("101.25"), LocalDate.of(2026, 1, 15), LocalTime.of(10, 30));
        long idQuote = quoteService.create(adminSession, quote);
        quote.setPrice(new BigDecimal("102.50"));
        assertTrue(quoteService.update(adminSession, quote));

        SecurityQuote securityQuote = new SecurityQuote(0, idQuote, idSecurity);
        long idSecurityQuote = securityQuoteService.create(adminSession, securityQuote);
        assertTrue(securityQuoteService.update(adminSession, securityQuote));

        BankDeposit bankDeposit = new BankDeposit(0, "Integration Deposit");
        long idDeposit = bankDepositService.create(adminSession, bankDeposit);
        bankDeposit.setName("Integration Deposit Updated");
        assertTrue(bankDepositService.update(adminSession, bankDeposit));

        Portfolio portfolio = new Portfolio(0, idClient, LocalDate.of(2026, 2, 1));
        long idPortfolio = portfolioService.create(adminSession, portfolio);
        portfolio.setFormationDate(LocalDate.of(2026, 2, 2));
        assertTrue(portfolioService.update(adminSession, portfolio));

        PortfolioBankDeposit portfolioBankDeposit = new PortfolioBankDeposit(
                idPortfolio,
                idDeposit,
                12,
                new BigDecimal("8.50"),
                new BigDecimal("100000.00")
        );
        assertTrue(portfolioBankDepositService.create(adminSession, portfolioBankDeposit));
        portfolioBankDeposit.setTermMonths(18);
        portfolioBankDeposit.setInterestRate(new BigDecimal("9.00"));
        portfolioBankDeposit.setAmount(new BigDecimal("150000.00"));
        assertTrue(portfolioBankDepositService.update(adminSession, portfolioBankDeposit));

        PortfolioSecurityQuote portfolioSecurityQuote = new PortfolioSecurityQuote(idPortfolio, idSecurityQuote, 10);
        assertTrue(portfolioSecurityQuoteService.create(adminSession, portfolioSecurityQuote));
        portfolioSecurityQuote.setQuantity(15);
        assertTrue(portfolioSecurityQuoteService.update(adminSession, portfolioSecurityQuote));

        assertClientCanSeeOnlyOwnRows(clientSession, idClient, idPortfolio, idDeposit, idSecurityQuote);
        assertClientCannotMutateRows(clientSession, client, security, quote, securityQuote,
                bankDeposit, portfolio, portfolioBankDeposit, portfolioSecurityQuote);

        assertTrue(portfolioSecurityQuoteService.delete(adminSession, idPortfolio, idSecurityQuote));
        assertTrue(portfolioBankDepositService.delete(adminSession, idPortfolio, idDeposit));
        assertTrue(portfolioService.delete(adminSession, idPortfolio));
        assertTrue(securityQuoteService.delete(adminSession, idSecurityQuote));
        assertTrue(quoteService.delete(adminSession, idQuote));
        assertTrue(securityService.delete(adminSession, idSecurity));
        assertTrue(bankDepositService.delete(adminSession, idDeposit));
        assertTrue(clientService.delete(adminSession, idClient));
        assertTrue(appUserDao.deleteById(idUser));
    }

    @Test
    void adminCanCreateListAndDeleteUserAccount() throws SQLException {
        UserSession adminSession = new UserSession(
                new AppUser(1, "integration_admin", "unused"),
                List.of(new Role(1, "ADMIN"))
        );

        String login = "integration_user_" + System.nanoTime();
        long idUser = userAccountService.create(adminSession, login, "SmokePass1!", "CLIENT");

        try {
            assertTrue(userAccountService.findAll(adminSession).stream()
                    .anyMatch(user -> user.getIdUser() == idUser
                            && login.equals(user.getLogin())
                            && user.getRoles().contains("CLIENT")));
            assertThrows(IllegalArgumentException.class, () -> userAccountService.delete(adminSession, 1));
            assertTrue(userAccountService.delete(adminSession, idUser));
            assertTrue(appUserDao.findById(idUser).isEmpty());
        } finally {
            appUserDao.deleteById(idUser);
        }
    }

    private void assertClientCanSeeOnlyOwnRows(UserSession clientSession, long idClient, long idPortfolio,
                                               long idDeposit, long idSecurityQuote) throws SQLException {
        List<Client> clients = clientService.findAvailableClients(clientSession);
        assertEquals(1, clients.size());
        assertEquals(idClient, clients.getFirst().getIdClient());

        List<Portfolio> portfolios = portfolioService.findAvailablePortfolios(clientSession);
        assertEquals(1, portfolios.size());
        assertEquals(idPortfolio, portfolios.getFirst().getIdPortfolio());

        List<PortfolioBankDeposit> portfolioBankDeposits =
                portfolioBankDepositService.findAvailablePortfolioBankDeposits(clientSession);
        assertEquals(1, portfolioBankDeposits.size());
        assertEquals(idPortfolio, portfolioBankDeposits.getFirst().getIdPortfolio());
        assertEquals(idDeposit, portfolioBankDeposits.getFirst().getIdDeposit());

        List<PortfolioSecurityQuote> portfolioSecurityQuotes =
                portfolioSecurityQuoteService.findAvailablePortfolioSecurityQuotes(clientSession);
        assertEquals(1, portfolioSecurityQuotes.size());
        assertEquals(idPortfolio, portfolioSecurityQuotes.getFirst().getIdPortfolio());
        assertEquals(idSecurityQuote, portfolioSecurityQuotes.getFirst().getIdSecurityQuote());
    }

    private void assertClientCannotMutateRows(UserSession clientSession, Client client, Security security,
                                              Quote quote, SecurityQuote securityQuote, BankDeposit bankDeposit,
                                              Portfolio portfolio, PortfolioBankDeposit portfolioBankDeposit,
                                              PortfolioSecurityQuote portfolioSecurityQuote) {
        assertFalse(clientService.canManageClients(clientSession));
        assertFalse(securityService.canManageSecurities(clientSession));
        assertFalse(quoteService.canManageQuotes(clientSession));
        assertFalse(securityQuoteService.canManageSecurityQuotes(clientSession));
        assertFalse(bankDepositService.canManageBankDeposits(clientSession));
        assertFalse(portfolioService.canManagePortfolios(clientSession));
        assertFalse(portfolioBankDepositService.canManagePortfolioBankDeposits(clientSession));
        assertFalse(portfolioSecurityQuoteService.canManagePortfolioSecurityQuotes(clientSession));

        assertThrows(SecurityException.class, () -> clientService.update(clientSession, client));
        assertThrows(SecurityException.class, () -> securityService.update(clientSession, security));
        assertThrows(SecurityException.class, () -> quoteService.update(clientSession, quote));
        assertThrows(SecurityException.class, () -> securityQuoteService.update(clientSession, securityQuote));
        assertThrows(SecurityException.class, () -> bankDepositService.update(clientSession, bankDeposit));
        assertThrows(SecurityException.class, () -> portfolioService.update(clientSession, portfolio));
        assertThrows(SecurityException.class, () -> portfolioBankDepositService.update(clientSession, portfolioBankDeposit));
        assertThrows(SecurityException.class, () -> portfolioSecurityQuoteService.update(clientSession, portfolioSecurityQuote));
    }
}
