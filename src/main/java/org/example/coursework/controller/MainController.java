package org.example.coursework.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import org.example.coursework.model.BankDeposit;
import org.example.coursework.model.Client;
import org.example.coursework.model.Portfolio;
import org.example.coursework.model.PortfolioBankDeposit;
import org.example.coursework.model.PortfolioSecurityQuote;
import org.example.coursework.model.Quote;
import org.example.coursework.model.Role;
import org.example.coursework.model.Security;
import org.example.coursework.model.SecurityQuote;
import org.example.coursework.model.UserAccount;
import org.example.coursework.service.AccountService;
import org.example.coursework.service.AuthService;
import org.example.coursework.service.BankDepositService;
import org.example.coursework.service.ClientService;
import org.example.coursework.service.PortfolioBankDepositService;
import org.example.coursework.service.PortfolioSecurityQuoteService;
import org.example.coursework.service.PortfolioService;
import org.example.coursework.service.QuoteService;
import org.example.coursework.service.RegistrationService;
import org.example.coursework.service.SecurityQuoteService;
import org.example.coursework.service.SecurityService;
import org.example.coursework.service.UserAccountService;
import org.example.coursework.service.UserSession;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainController {
    private static final DateTimeFormatter QUOTE_TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final AuthService authService = new AuthService();
    private final ClientService clientService = new ClientService();
    private final SecurityService securityService = new SecurityService();
    private final QuoteService quoteService = new QuoteService();
    private final SecurityQuoteService securityQuoteService = new SecurityQuoteService();
    private final BankDepositService bankDepositService = new BankDepositService();
    private final PortfolioService portfolioService = new PortfolioService();
    private final PortfolioBankDepositService portfolioBankDepositService = new PortfolioBankDepositService();
    private final PortfolioSecurityQuoteService portfolioSecurityQuoteService = new PortfolioSecurityQuoteService();
    private final RegistrationService registrationService = new RegistrationService();
    private final AccountService accountService = new AccountService();
    private final UserAccountService userAccountService = new UserAccountService();
    private UserSession currentSession;

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    @FXML
    private Label userLabel;

    @FXML
    private Label rolesLabel;

    @FXML
    private Button loginButton;

    @FXML
    private Button logoutButton;

    @FXML
    private VBox authPane;

    @FXML
    private VBox appPane;

    @FXML
    private TableView<Client> clientsTable;

    @FXML
    private TableColumn<Client, String> idClientColumn;

    @FXML
    private TableColumn<Client, String> idUserColumn;

    @FXML
    private TableColumn<Client, String> nameColumn;

    @FXML
    private TableColumn<Client, String> ownershipTypeColumn;

    @FXML
    private TableColumn<Client, String> addressColumn;

    @FXML
    private TableColumn<Client, String> phoneColumn;

    @FXML
    private TextField idClientField;

    @FXML
    private TextField idUserField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField ownershipTypeField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField phoneField;

    @FXML
    private Button createClientButton;

    @FXML
    private Button updateClientButton;

    @FXML
    private Button deleteClientButton;

    @FXML
    private TableView<UserAccount> usersTable;

    @FXML
    private TableColumn<UserAccount, String> userIdColumn;

    @FXML
    private TableColumn<UserAccount, String> userLoginColumn;

    @FXML
    private TableColumn<UserAccount, String> userRolesColumn;

    @FXML
    private TextField userIdField;

    @FXML
    private TextField userLoginField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private TextField userRoleField;

    @FXML
    private Button createUserButton;

    @FXML
    private Button deleteUserButton;

    @FXML
    private TableView<Security> securitiesTable;

    @FXML
    private TableColumn<Security, String> idSecurityColumn;

    @FXML
    private TableColumn<Security, String> securityNameColumn;

    @FXML
    private TableColumn<Security, String> securityTypeColumn;

    @FXML
    private TextField idSecurityField;

    @FXML
    private TextField securityNameField;

    @FXML
    private TextField securityTypeField;

    @FXML
    private Button createSecurityButton;

    @FXML
    private Button updateSecurityButton;

    @FXML
    private Button deleteSecurityButton;

    @FXML
    private TableView<Quote> quotesTable;

    @FXML
    private TableColumn<Quote, String> idQuoteColumn;

    @FXML
    private TableColumn<Quote, String> quotePriceColumn;

    @FXML
    private TableColumn<Quote, String> quoteDateColumn;

    @FXML
    private TableColumn<Quote, String> quoteTimeColumn;

    @FXML
    private TextField idQuoteField;

    @FXML
    private TextField quotePriceField;

    @FXML
    private TextField quoteDateField;

    @FXML
    private TextField quoteTimeField;

    @FXML
    private Button createQuoteButton;

    @FXML
    private Button updateQuoteButton;

    @FXML
    private Button deleteQuoteButton;

    @FXML
    private TableView<SecurityQuote> securityQuotesTable;

    @FXML
    private TableColumn<SecurityQuote, String> idSecurityQuoteColumn;

    @FXML
    private TableColumn<SecurityQuote, String> securityQuoteIdQuoteColumn;

    @FXML
    private TableColumn<SecurityQuote, String> securityQuoteIdSecurityColumn;

    @FXML
    private TextField idSecurityQuoteField;

    @FXML
    private TextField securityQuoteIdQuoteField;

    @FXML
    private TextField securityQuoteIdSecurityField;

    @FXML
    private Button createSecurityQuoteButton;

    @FXML
    private Button updateSecurityQuoteButton;

    @FXML
    private Button deleteSecurityQuoteButton;

    @FXML
    private TableView<BankDeposit> bankDepositsTable;

    @FXML
    private TableColumn<BankDeposit, String> idDepositColumn;

    @FXML
    private TableColumn<BankDeposit, String> bankDepositNameColumn;

    @FXML
    private TextField idDepositField;

    @FXML
    private TextField bankDepositNameField;

    @FXML
    private Button createBankDepositButton;

    @FXML
    private Button updateBankDepositButton;

    @FXML
    private Button deleteBankDepositButton;

    @FXML
    private TableView<Portfolio> portfoliosTable;

    @FXML
    private TableColumn<Portfolio, String> idPortfolioColumn;

    @FXML
    private TableColumn<Portfolio, String> portfolioIdClientColumn;

    @FXML
    private TableColumn<Portfolio, String> portfolioFormationDateColumn;

    @FXML
    private TextField idPortfolioField;

    @FXML
    private TextField portfolioIdClientField;

    @FXML
    private TextField portfolioFormationDateField;

    @FXML
    private Button createPortfolioButton;

    @FXML
    private Button updatePortfolioButton;

    @FXML
    private Button deletePortfolioButton;

    @FXML
    private TableView<PortfolioBankDeposit> portfolioBankDepositsTable;

    @FXML
    private TableColumn<PortfolioBankDeposit, String> portfolioBankDepositIdPortfolioColumn;

    @FXML
    private TableColumn<PortfolioBankDeposit, String> portfolioBankDepositIdDepositColumn;

    @FXML
    private TableColumn<PortfolioBankDeposit, String> portfolioBankDepositTermMonthsColumn;

    @FXML
    private TableColumn<PortfolioBankDeposit, String> portfolioBankDepositInterestRateColumn;

    @FXML
    private TableColumn<PortfolioBankDeposit, String> portfolioBankDepositAmountColumn;

    @FXML
    private TextField portfolioBankDepositIdPortfolioField;

    @FXML
    private TextField portfolioBankDepositIdDepositField;

    @FXML
    private TextField portfolioBankDepositTermMonthsField;

    @FXML
    private TextField portfolioBankDepositInterestRateField;

    @FXML
    private TextField portfolioBankDepositAmountField;

    @FXML
    private Button createPortfolioBankDepositButton;

    @FXML
    private Button updatePortfolioBankDepositButton;

    @FXML
    private Button deletePortfolioBankDepositButton;

    @FXML
    private TableView<PortfolioSecurityQuote> portfolioSecurityQuotesTable;

    @FXML
    private TableColumn<PortfolioSecurityQuote, String> portfolioSecurityQuoteIdPortfolioColumn;

    @FXML
    private TableColumn<PortfolioSecurityQuote, String> portfolioSecurityQuoteIdSecurityQuoteColumn;

    @FXML
    private TableColumn<PortfolioSecurityQuote, String> portfolioSecurityQuoteQuantityColumn;

    @FXML
    private TextField portfolioSecurityQuoteIdPortfolioField;

    @FXML
    private TextField portfolioSecurityQuoteIdSecurityQuoteField;

    @FXML
    private TextField portfolioSecurityQuoteQuantityField;

    @FXML
    private Button createPortfolioSecurityQuoteButton;

    @FXML
    private Button updatePortfolioSecurityQuoteButton;

    @FXML
    private Button deletePortfolioSecurityQuoteButton;

    @FXML
    private TextField registerLoginField;

    @FXML
    private PasswordField registerPasswordField;

    @FXML
    private TextField registerNameField;

    @FXML
    private TextField registerOwnershipTypeField;

    @FXML
    private TextField registerAddressField;

    @FXML
    private TextField registerPhoneField;

    @FXML
    private TextField accountLoginField;

    @FXML
    private PasswordField accountPasswordField;

    @FXML
    private Button updateAccountButton;

    @FXML
    private void initialize() {
        configureUserTable();
        configureClientTable();
        configureSecurityTable();
        configureQuoteTable();
        configureSecurityQuoteTable();
        configureBankDepositTable();
        configurePortfolioTable();
        configurePortfolioBankDepositTable();
        configurePortfolioSecurityQuoteTable();
        showLoggedOutState();
    }

    @FXML
    private void handleLogin() {
        String login = loginField.getText();
        String password = passwordField.getText();

        try {
            Optional<UserSession> session = authService.login(login, password);
            if (session.isPresent()) {
                currentSession = session.get();
                loadUsers();
                loadClients();
                loadSecurities();
                loadQuotes();
                loadSecurityQuotes();
                loadBankDeposits();
                loadPortfolios();
                loadPortfolioBankDeposits();
                loadPortfolioSecurityQuotes();
                showLoggedInState();
                return;
            }

            statusLabel.setText("Неверный логин или пароль.");
        } catch (SQLException exception) {
            currentSession = null;
            usersTable.getItems().clear();
            clientsTable.getItems().clear();
            securitiesTable.getItems().clear();
            quotesTable.getItems().clear();
            securityQuotesTable.getItems().clear();
            bankDepositsTable.getItems().clear();
            portfoliosTable.getItems().clear();
            portfolioBankDepositsTable.getItems().clear();
            portfolioSecurityQuotesTable.getItems().clear();
            clearUserForm();
            clearClientForm();
            clearSecurityForm();
            clearQuoteForm();
            clearSecurityQuoteForm();
            clearBankDepositForm();
            clearPortfolioForm();
            clearPortfolioBankDepositForm();
            clearPortfolioSecurityQuoteForm();
            showLoggedOutState();
            statusLabel.setText("Ошибка подключения к базе данных.");
        }
    }

    @FXML
    private void handleLogout() {
        currentSession = null;
        passwordField.clear();
        usersTable.getItems().clear();
        clientsTable.getItems().clear();
        securitiesTable.getItems().clear();
        quotesTable.getItems().clear();
        securityQuotesTable.getItems().clear();
        bankDepositsTable.getItems().clear();
        portfoliosTable.getItems().clear();
        portfolioBankDepositsTable.getItems().clear();
        portfolioSecurityQuotesTable.getItems().clear();
        clearClientForm();
        clearSecurityForm();
        clearQuoteForm();
        clearSecurityQuoteForm();
        clearBankDepositForm();
        clearPortfolioForm();
        clearPortfolioBankDepositForm();
        clearPortfolioSecurityQuoteForm();
        clearAccountForm();
        clearUserForm();
        showLoggedOutState();
    }

    @FXML
    private void handleRegisterClient() {
        try {
            registrationService.registerClient(
                    registerLoginField.getText(),
                    registerPasswordField.getText(),
                    registerNameField.getText(),
                    registerOwnershipTypeField.getText(),
                    registerAddressField.getText(),
                    registerPhoneField.getText()
            );
            clearRegistrationForm();
            if (currentSession != null) {
                loadClients();
            }
            statusLabel.setText("Клиент зарегистрирован.");
        } catch (IllegalArgumentException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при регистрации.");
        }
    }

    @FXML
    private void handleUpdateAccount() {
        try {
            accountService.updateRegistrationData(
                    currentSession,
                    accountLoginField.getText(),
                    accountPasswordField.getText()
            );
            accountPasswordField.clear();
            showLoggedInState();
            statusLabel.setText("Регистрационные данные обновлены.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении регистрационных данных.");
        }
    }

    @FXML
    private void handleCreateClient() {
        try {
            Client client = readClientFromForm(false);
            clientService.create(currentSession, client);
            loadClients();
            clearClientForm();
            statusLabel.setText("Клиент добавлен.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении клиента.");
        }
    }

    @FXML
    private void handleUpdateClient() {
        try {
            Client client = readClientFromForm(true);
            if (clientService.update(currentSession, client)) {
                loadClients();
                statusLabel.setText("Клиент обновлен.");
                return;
            }

            showWarning("Клиент не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении клиента.");
        }
    }

    @FXML
    private void handleDeleteClient() {
        try {
            long idClient = parseLong(idClientField.getText(), "Идентификатор клиента");
            if (clientService.delete(currentSession, idClient)) {
                loadClients();
                clearClientForm();
                statusLabel.setText("Клиент удален.");
                return;
            }

            showWarning("Клиент не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении клиента.");
        }
    }

    @FXML
    private void handleClearClientForm() {
        clearClientForm();
    }

    @FXML
    private void handleCreateUser() {
        try {
            userAccountService.create(
                    currentSession,
                    userLoginField.getText(),
                    userPasswordField.getText(),
                    userRoleField.getText()
            );
            loadUsers();
            clearUserForm();
            statusLabel.setText("Пользователь добавлен.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении пользователя.");
        }
    }

    @FXML
    private void handleDeleteUser() {
        try {
            long idUser = parseLong(userIdField.getText(), "Идентификатор пользователя");
            if (userAccountService.delete(currentSession, idUser)) {
                loadUsers();
                loadClients();
                loadPortfolios();
                loadPortfolioBankDeposits();
                loadPortfolioSecurityQuotes();
                clearUserForm();
                statusLabel.setText("Пользователь удален.");
                return;
            }

            showWarning("Пользователь не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении пользователя.");
        }
    }

    @FXML
    private void handleClearUserForm() {
        clearUserForm();
    }

    @FXML
    private void handleCreateSecurity() {
        try {
            Security security = readSecurityFromForm(false);
            securityService.create(currentSession, security);
            loadSecurities();
            clearSecurityForm();
            statusLabel.setText("Ценная бумага добавлена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении ценной бумаги.");
        }
    }

    @FXML
    private void handleUpdateSecurity() {
        try {
            Security security = readSecurityFromForm(true);
            if (securityService.update(currentSession, security)) {
                loadSecurities();
                statusLabel.setText("Ценная бумага обновлена.");
                return;
            }

            showWarning("Ценная бумага не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении ценной бумаги.");
        }
    }

    @FXML
    private void handleDeleteSecurity() {
        try {
            long idSecurity = parseLong(idSecurityField.getText(), "Идентификатор ценной бумаги");
            if (securityService.delete(currentSession, idSecurity)) {
                loadSecurities();
                clearSecurityForm();
                statusLabel.setText("Ценная бумага удалена.");
                return;
            }

            showWarning("Ценная бумага не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении ценной бумаги.");
        }
    }

    @FXML
    private void handleClearSecurityForm() {
        clearSecurityForm();
    }

    @FXML
    private void handleCreateQuote() {
        try {
            Quote quote = readQuoteFromForm(false);
            quoteService.create(currentSession, quote);
            loadQuotes();
            clearQuoteForm();
            statusLabel.setText("Котировка добавлена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении котировки.");
        }
    }

    @FXML
    private void handleUpdateQuote() {
        try {
            Quote quote = readQuoteFromForm(true);
            if (quoteService.update(currentSession, quote)) {
                loadQuotes();
                statusLabel.setText("Котировка обновлена.");
                return;
            }

            showWarning("Котировка не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении котировки.");
        }
    }

    @FXML
    private void handleDeleteQuote() {
        try {
            long idQuote = parseLong(idQuoteField.getText(), "Идентификатор котировки");
            if (quoteService.delete(currentSession, idQuote)) {
                loadQuotes();
                clearQuoteForm();
                statusLabel.setText("Котировка удалена.");
                return;
            }

            showWarning("Котировка не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении котировки.");
        }
    }

    @FXML
    private void handleClearQuoteForm() {
        clearQuoteForm();
    }

    @FXML
    private void handleCreateSecurityQuote() {
        try {
            SecurityQuote securityQuote = readSecurityQuoteFromForm(false);
            securityQuoteService.create(currentSession, securityQuote);
            loadSecurityQuotes();
            clearSecurityQuoteForm();
            statusLabel.setText("Связь ценной бумаги и котировки добавлена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении связи.");
        }
    }

    @FXML
    private void handleUpdateSecurityQuote() {
        try {
            SecurityQuote securityQuote = readSecurityQuoteFromForm(true);
            if (securityQuoteService.update(currentSession, securityQuote)) {
                loadSecurityQuotes();
                statusLabel.setText("Связь ценной бумаги и котировки обновлена.");
                return;
            }

            showWarning("Связь ценной бумаги и котировки не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении связи.");
        }
    }

    @FXML
    private void handleDeleteSecurityQuote() {
        try {
            long idSecurityQuote = parseLong(idSecurityQuoteField.getText(), "Идентификатор связи");
            if (securityQuoteService.delete(currentSession, idSecurityQuote)) {
                loadSecurityQuotes();
                clearSecurityQuoteForm();
                statusLabel.setText("Связь ценной бумаги и котировки удалена.");
                return;
            }

            showWarning("Связь ценной бумаги и котировки не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении связи.");
        }
    }

    @FXML
    private void handleClearSecurityQuoteForm() {
        clearSecurityQuoteForm();
    }

    @FXML
    private void handleCreateBankDeposit() {
        try {
            BankDeposit bankDeposit = readBankDepositFromForm(false);
            bankDepositService.create(currentSession, bankDeposit);
            loadBankDeposits();
            clearBankDepositForm();
            statusLabel.setText("Банковский депозит добавлен.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении банковского депозита.");
        }
    }

    @FXML
    private void handleUpdateBankDeposit() {
        try {
            BankDeposit bankDeposit = readBankDepositFromForm(true);
            if (bankDepositService.update(currentSession, bankDeposit)) {
                loadBankDeposits();
                statusLabel.setText("Банковский депозит обновлен.");
                return;
            }

            showWarning("Банковский депозит не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении банковского депозита.");
        }
    }

    @FXML
    private void handleDeleteBankDeposit() {
        try {
            long idDeposit = parseLong(idDepositField.getText(), "Идентификатор банковского депозита");
            if (bankDepositService.delete(currentSession, idDeposit)) {
                loadBankDeposits();
                clearBankDepositForm();
                statusLabel.setText("Банковский депозит удален.");
                return;
            }

            showWarning("Банковский депозит не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении банковского депозита.");
        }
    }

    @FXML
    private void handleClearBankDepositForm() {
        clearBankDepositForm();
    }

    @FXML
    private void handleCreatePortfolio() {
        try {
            Portfolio portfolio = readPortfolioFromForm(false);
            portfolioService.create(currentSession, portfolio);
            loadPortfolios();
            clearPortfolioForm();
            statusLabel.setText("Портфель добавлен.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении портфеля.");
        }
    }

    @FXML
    private void handleUpdatePortfolio() {
        try {
            Portfolio portfolio = readPortfolioFromForm(true);
            if (portfolioService.update(currentSession, portfolio)) {
                loadPortfolios();
                statusLabel.setText("Портфель обновлен.");
                return;
            }

            showWarning("Портфель не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении портфеля.");
        }
    }

    @FXML
    private void handleDeletePortfolio() {
        try {
            long idPortfolio = parseLong(idPortfolioField.getText(), "Идентификатор портфеля");
            if (portfolioService.delete(currentSession, idPortfolio)) {
                loadPortfolios();
                clearPortfolioForm();
                statusLabel.setText("Портфель удален.");
                return;
            }

            showWarning("Портфель не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении портфеля.");
        }
    }

    @FXML
    private void handleClearPortfolioForm() {
        clearPortfolioForm();
    }

    @FXML
    private void handleCreatePortfolioBankDeposit() {
        try {
            PortfolioBankDeposit portfolioBankDeposit = readPortfolioBankDepositFromForm();
            portfolioBankDepositService.create(currentSession, portfolioBankDeposit);
            loadPortfolioBankDeposits();
            clearPortfolioBankDepositForm();
            statusLabel.setText("Банковский депозит добавлен в портфель.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении депозита в портфель.");
        }
    }

    @FXML
    private void handleUpdatePortfolioBankDeposit() {
        try {
            PortfolioBankDeposit portfolioBankDeposit = readPortfolioBankDepositFromForm();
            if (portfolioBankDepositService.update(currentSession, portfolioBankDeposit)) {
                loadPortfolioBankDeposits();
                statusLabel.setText("Банковский депозит в портфеле обновлен.");
                return;
            }

            showWarning("Банковский депозит в портфеле не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении депозита в портфеле.");
        }
    }

    @FXML
    private void handleDeletePortfolioBankDeposit() {
        try {
            long idPortfolio = parseLong(portfolioBankDepositIdPortfolioField.getText(), "Идентификатор портфеля");
            long idDeposit = parseLong(portfolioBankDepositIdDepositField.getText(), "Идентификатор банковского депозита");
            if (portfolioBankDepositService.delete(currentSession, idPortfolio, idDeposit)) {
                loadPortfolioBankDeposits();
                clearPortfolioBankDepositForm();
                statusLabel.setText("Банковский депозит удален из портфеля.");
                return;
            }

            showWarning("Банковский депозит в портфеле не найден.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении депозита из портфеля.");
        }
    }

    @FXML
    private void handleClearPortfolioBankDepositForm() {
        clearPortfolioBankDepositForm();
    }

    @FXML
    private void handleCreatePortfolioSecurityQuote() {
        try {
            PortfolioSecurityQuote portfolioSecurityQuote = readPortfolioSecurityQuoteFromForm();
            portfolioSecurityQuoteService.create(currentSession, portfolioSecurityQuote);
            loadPortfolioSecurityQuotes();
            clearPortfolioSecurityQuoteForm();
            statusLabel.setText("Ценная бумага добавлена в портфель.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при добавлении ценной бумаги в портфель.");
        }
    }

    @FXML
    private void handleUpdatePortfolioSecurityQuote() {
        try {
            PortfolioSecurityQuote portfolioSecurityQuote = readPortfolioSecurityQuoteFromForm();
            if (portfolioSecurityQuoteService.update(currentSession, portfolioSecurityQuote)) {
                loadPortfolioSecurityQuotes();
                statusLabel.setText("Ценная бумага в портфеле обновлена.");
                return;
            }

            showWarning("Ценная бумага в портфеле не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при обновлении ценной бумаги в портфеле.");
        }
    }

    @FXML
    private void handleDeletePortfolioSecurityQuote() {
        try {
            long idPortfolio = parseLong(portfolioSecurityQuoteIdPortfolioField.getText(), "Идентификатор портфеля");
            long idSecurityQuote = parseLong(
                    portfolioSecurityQuoteIdSecurityQuoteField.getText(),
                    "Идентификатор связи ценной бумаги и котировки"
            );
            if (portfolioSecurityQuoteService.delete(currentSession, idPortfolio, idSecurityQuote)) {
                loadPortfolioSecurityQuotes();
                clearPortfolioSecurityQuoteForm();
                statusLabel.setText("Ценная бумага удалена из портфеля.");
                return;
            }

            showWarning("Ценная бумага в портфеле не найдена.");
        } catch (IllegalArgumentException | SecurityException exception) {
            showWarning(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("Ошибка базы данных при удалении ценной бумаги из портфеля.");
        }
    }

    @FXML
    private void handleClearPortfolioSecurityQuoteForm() {
        clearPortfolioSecurityQuoteForm();
    }

    private void configureUserTable() {
        userIdColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdUser())));
        userLoginColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getLogin()));
        userRolesColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getRoles()));

        usersTable.getSelectionModel().selectedItemProperty().addListener((observable, oldUser, newUser) -> {
            if (newUser != null) {
                fillUserForm(newUser);
            }
        });
    }

    private void configureClientTable() {
        idClientColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdClient())));
        idUserColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdUser())));
        nameColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        ownershipTypeColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getOwnershipType()));
        addressColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAddress()));
        phoneColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPhone()));

        clientsTable.getSelectionModel().selectedItemProperty().addListener((observable, oldClient, newClient) -> {
            if (newClient != null) {
                fillClientForm(newClient);
            }
        });
    }

    private void configureSecurityTable() {
        idSecurityColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdSecurity())));
        securityNameColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        securityTypeColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getType()));

        securitiesTable.getSelectionModel().selectedItemProperty().addListener((observable, oldSecurity, newSecurity) -> {
            if (newSecurity != null) {
                fillSecurityForm(newSecurity);
            }
        });
    }

    private void configureQuoteTable() {
        idQuoteColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdQuote())));
        quotePriceColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPrice().toPlainString()));
        quoteDateColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getQuoteDate())));
        quoteTimeColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getQuoteTime())));

        quotesTable.getSelectionModel().selectedItemProperty().addListener((observable, oldQuote, newQuote) -> {
            if (newQuote != null) {
                fillQuoteForm(newQuote);
            }
        });
    }

    private void configureSecurityQuoteTable() {
        idSecurityQuoteColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdSecurityQuote())));
        securityQuoteIdQuoteColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdQuote())));
        securityQuoteIdSecurityColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdSecurity())));

        securityQuotesTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillSecurityQuoteForm(newValue);
            }
        });
    }

    private void configureBankDepositTable() {
        idDepositColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdDeposit())));
        bankDepositNameColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));

        bankDepositsTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillBankDepositForm(newValue);
            }
        });
    }

    private void configurePortfolioTable() {
        idPortfolioColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdPortfolio())));
        portfolioIdClientColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdClient())));
        portfolioFormationDateColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getFormationDate())));

        portfoliosTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillPortfolioForm(newValue);
            }
        });
    }

    private void configurePortfolioBankDepositTable() {
        portfolioBankDepositIdPortfolioColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdPortfolio())));
        portfolioBankDepositIdDepositColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdDeposit())));
        portfolioBankDepositTermMonthsColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getTermMonths())));
        portfolioBankDepositInterestRateColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getInterestRate().toPlainString()));
        portfolioBankDepositAmountColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAmount().toPlainString()));

        portfolioBankDepositsTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillPortfolioBankDepositForm(newValue);
            }
        });
    }

    private void configurePortfolioSecurityQuoteTable() {
        portfolioSecurityQuoteIdPortfolioColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdPortfolio())));
        portfolioSecurityQuoteIdSecurityQuoteColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getIdSecurityQuote())));
        portfolioSecurityQuoteQuantityColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getQuantity())));

        portfolioSecurityQuotesTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillPortfolioSecurityQuoteForm(newValue);
            }
        });
    }

    private void showLoggedInState() {
        showPane(authPane, false);
        showPane(appPane, true);
        loginField.setDisable(true);
        passwordField.setDisable(true);
        loginButton.setDisable(true);
        logoutButton.setDisable(false);
        usersTable.setDisable(!userAccountService.canManageUsers(currentSession));
        clientsTable.setDisable(false);
        securitiesTable.setDisable(false);
        quotesTable.setDisable(false);
        securityQuotesTable.setDisable(false);
        bankDepositsTable.setDisable(false);
        portfoliosTable.setDisable(false);
        portfolioBankDepositsTable.setDisable(false);
        portfolioSecurityQuotesTable.setDisable(false);

        String roles = currentSession.getRoles().stream()
                .map(role -> getRoleDisplayName(role.getName()))
                .collect(Collectors.joining(", "));

        userLabel.setText("Пользователь: " + currentSession.getUser().getLogin());
        rolesLabel.setText("Роли: " + roles);
        statusLabel.setText("Авторизация выполнена.");
        accountLoginField.setText(currentSession.getUser().getLogin());
        accountPasswordField.clear();
        updateAccountButton.setDisable(false);
        accountLoginField.setDisable(false);
        accountPasswordField.setDisable(false);
        setUserControlsEnabled(userAccountService.canManageUsers(currentSession));
        setClientControlsEnabled(clientService.canManageClients(currentSession));
        setSecurityControlsEnabled(securityService.canManageSecurities(currentSession));
        setQuoteControlsEnabled(quoteService.canManageQuotes(currentSession));
        setSecurityQuoteControlsEnabled(securityQuoteService.canManageSecurityQuotes(currentSession));
        setBankDepositControlsEnabled(bankDepositService.canManageBankDeposits(currentSession));
        setPortfolioControlsEnabled(portfolioService.canManagePortfolios(currentSession));
        setPortfolioBankDepositControlsEnabled(portfolioBankDepositService.canManagePortfolioBankDeposits(currentSession));
        setPortfolioSecurityQuoteControlsEnabled(portfolioSecurityQuoteService.canManagePortfolioSecurityQuotes(currentSession));
    }

    private void showLoggedOutState() {
        showPane(authPane, true);
        showPane(appPane, false);
        loginField.setDisable(false);
        passwordField.setDisable(false);
        loginButton.setDisable(false);
        logoutButton.setDisable(true);
        usersTable.setDisable(true);
        clientsTable.setDisable(true);
        securitiesTable.setDisable(true);
        quotesTable.setDisable(true);
        securityQuotesTable.setDisable(true);
        bankDepositsTable.setDisable(true);
        portfoliosTable.setDisable(true);
        portfolioBankDepositsTable.setDisable(true);
        portfolioSecurityQuotesTable.setDisable(true);
        setUserControlsEnabled(false);
        setClientControlsEnabled(false);
        setSecurityControlsEnabled(false);
        setQuoteControlsEnabled(false);
        setSecurityQuoteControlsEnabled(false);
        setBankDepositControlsEnabled(false);
        setPortfolioControlsEnabled(false);
        setPortfolioBankDepositControlsEnabled(false);
        setPortfolioSecurityQuoteControlsEnabled(false);

        userLabel.setText("Пользователь: не выполнен вход");
        rolesLabel.setText("Роли: -");
        statusLabel.setText("Введите логин и пароль.");
        clearAccountForm();
        updateAccountButton.setDisable(true);
        accountLoginField.setDisable(true);
        accountPasswordField.setDisable(true);
    }

    private void showPane(VBox pane, boolean visible) {
        pane.setVisible(visible);
        pane.setManaged(visible);
    }

    private String getRoleDisplayName(String roleName) {
        return switch (roleName) {
            case "ADMIN" -> "Администратор";
            case "CLIENT" -> "Клиент";
            default -> roleName;
        };
    }

    private void loadUsers() throws SQLException {
        if (!userAccountService.canManageUsers(currentSession)) {
            usersTable.getItems().clear();
            return;
        }

        List<UserAccount> users = userAccountService.findAll(currentSession);
        usersTable.getItems().setAll(users);
    }

    private void loadClients() throws SQLException {
        List<Client> clients = clientService.findAvailableClients(currentSession);
        clientsTable.getItems().setAll(clients);
    }

    private void loadSecurities() throws SQLException {
        List<Security> securities = securityService.findAll(currentSession);
        securitiesTable.getItems().setAll(securities);
    }

    private void loadQuotes() throws SQLException {
        List<Quote> quotes = quoteService.findAll(currentSession);
        quotesTable.getItems().setAll(quotes);
    }

    private void loadSecurityQuotes() throws SQLException {
        List<SecurityQuote> securityQuotes = securityQuoteService.findAll(currentSession);
        securityQuotesTable.getItems().setAll(securityQuotes);
    }

    private void loadBankDeposits() throws SQLException {
        List<BankDeposit> bankDeposits = bankDepositService.findAll(currentSession);
        bankDepositsTable.getItems().setAll(bankDeposits);
    }

    private void loadPortfolios() throws SQLException {
        List<Portfolio> portfolios = portfolioService.findAvailablePortfolios(currentSession);
        portfoliosTable.getItems().setAll(portfolios);
    }

    private void loadPortfolioBankDeposits() throws SQLException {
        List<PortfolioBankDeposit> portfolioBankDeposits =
                portfolioBankDepositService.findAvailablePortfolioBankDeposits(currentSession);
        portfolioBankDepositsTable.getItems().setAll(portfolioBankDeposits);
    }

    private void loadPortfolioSecurityQuotes() throws SQLException {
        List<PortfolioSecurityQuote> portfolioSecurityQuotes =
                portfolioSecurityQuoteService.findAvailablePortfolioSecurityQuotes(currentSession);
        portfolioSecurityQuotesTable.getItems().setAll(portfolioSecurityQuotes);
    }

    private Client readClientFromForm(boolean requireIdClient) {
        long idClient = 0;
        if (requireIdClient) {
            idClient = parseLong(idClientField.getText(), "Идентификатор клиента");
        }

        long idUser = parseLong(idUserField.getText(), "Идентификатор пользователя");
        return new Client(
                idClient,
                idUser,
                nameField.getText(),
                ownershipTypeField.getText(),
                addressField.getText(),
                phoneField.getText()
        );
    }

    private Security readSecurityFromForm(boolean requireIdSecurity) {
        long idSecurity = 0;
        if (requireIdSecurity) {
            idSecurity = parseLong(idSecurityField.getText(), "Идентификатор ценной бумаги");
        }

        return new Security(
                idSecurity,
                securityNameField.getText(),
                securityTypeField.getText()
        );
    }

    private Quote readQuoteFromForm(boolean requireIdQuote) {
        long idQuote = 0;
        if (requireIdQuote) {
            idQuote = parseLong(idQuoteField.getText(), "Идентификатор котировки");
        }

        return new Quote(
                idQuote,
                parseBigDecimal(quotePriceField.getText(), "Цена котировки"),
                parseLocalDate(quoteDateField.getText()),
                parseLocalTime(quoteTimeField.getText())
        );
    }

    private SecurityQuote readSecurityQuoteFromForm(boolean requireIdSecurityQuote) {
        long idSecurityQuote = 0;
        if (requireIdSecurityQuote) {
            idSecurityQuote = parseLong(idSecurityQuoteField.getText(), "Идентификатор связи");
        }

        return new SecurityQuote(
                idSecurityQuote,
                parseLong(securityQuoteIdQuoteField.getText(), "Идентификатор котировки"),
                parseLong(securityQuoteIdSecurityField.getText(), "Идентификатор ценной бумаги")
        );
    }

    private BankDeposit readBankDepositFromForm(boolean requireIdDeposit) {
        long idDeposit = 0;
        if (requireIdDeposit) {
            idDeposit = parseLong(idDepositField.getText(), "Идентификатор банковского депозита");
        }

        return new BankDeposit(
                idDeposit,
                bankDepositNameField.getText()
        );
    }

    private Portfolio readPortfolioFromForm(boolean requireIdPortfolio) {
        long idPortfolio = 0;
        if (requireIdPortfolio) {
            idPortfolio = parseLong(idPortfolioField.getText(), "Идентификатор портфеля");
        }

        return new Portfolio(
                idPortfolio,
                parseLong(portfolioIdClientField.getText(), "Идентификатор клиента"),
                parseLocalDate(portfolioFormationDateField.getText(), "Дата формирования портфеля")
        );
    }

    private PortfolioBankDeposit readPortfolioBankDepositFromForm() {
        return new PortfolioBankDeposit(
                parseLong(portfolioBankDepositIdPortfolioField.getText(), "Идентификатор портфеля"),
                parseLong(portfolioBankDepositIdDepositField.getText(), "Идентификатор банковского депозита"),
                parseInt(portfolioBankDepositTermMonthsField.getText(), "Срок депозита"),
                parseBigDecimal(portfolioBankDepositInterestRateField.getText(), "Процентная ставка"),
                parseBigDecimal(portfolioBankDepositAmountField.getText(), "Сумма депозита")
        );
    }

    private PortfolioSecurityQuote readPortfolioSecurityQuoteFromForm() {
        return new PortfolioSecurityQuote(
                parseLong(portfolioSecurityQuoteIdPortfolioField.getText(), "Идентификатор портфеля"),
                parseLong(
                        portfolioSecurityQuoteIdSecurityQuoteField.getText(),
                        "Идентификатор связи ценной бумаги и котировки"
                ),
                parseInt(portfolioSecurityQuoteQuantityField.getText(), "Количество")
        );
    }

    private long parseLong(String value, String fieldName) {
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " должен быть числом.");
        }
    }

    private int parseInt(String value, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " должен быть числом.");
        }
    }

    private BigDecimal parseBigDecimal(String value, String fieldName) {
        try {
            return new BigDecimal(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " должна быть числом.");
        }
    }

    private LocalDate parseLocalDate(String value) {
        return parseLocalDate(value, "Дата котировки");
    }

    private LocalDate parseLocalDate(String value, String fieldName) {
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException(fieldName + " должна быть в формате yyyy-mm-dd.");
        }
    }

    private LocalTime parseLocalTime(String value) {
        try {
            return LocalTime.parse(value.trim(), QUOTE_TIME_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("Время котировки должно быть в формате HH:mm:ss.");
        }
    }

    private void fillClientForm(Client client) {
        idClientField.setText(String.valueOf(client.getIdClient()));
        idUserField.setText(String.valueOf(client.getIdUser()));
        nameField.setText(client.getName());
        ownershipTypeField.setText(client.getOwnershipType());
        addressField.setText(client.getAddress());
        phoneField.setText(client.getPhone());
    }

    private void fillUserForm(UserAccount userAccount) {
        userIdField.setText(String.valueOf(userAccount.getIdUser()));
        userLoginField.setText(userAccount.getLogin());
        userPasswordField.clear();
        userRoleField.setText(userAccount.getRoles());
    }

    private void fillSecurityForm(Security security) {
        idSecurityField.setText(String.valueOf(security.getIdSecurity()));
        securityNameField.setText(security.getName());
        securityTypeField.setText(security.getType());
    }

    private void fillQuoteForm(Quote quote) {
        idQuoteField.setText(String.valueOf(quote.getIdQuote()));
        quotePriceField.setText(quote.getPrice().toPlainString());
        quoteDateField.setText(String.valueOf(quote.getQuoteDate()));
        quoteTimeField.setText(String.valueOf(quote.getQuoteTime()));
    }

    private void fillSecurityQuoteForm(SecurityQuote securityQuote) {
        idSecurityQuoteField.setText(String.valueOf(securityQuote.getIdSecurityQuote()));
        securityQuoteIdQuoteField.setText(String.valueOf(securityQuote.getIdQuote()));
        securityQuoteIdSecurityField.setText(String.valueOf(securityQuote.getIdSecurity()));
    }

    private void fillBankDepositForm(BankDeposit bankDeposit) {
        idDepositField.setText(String.valueOf(bankDeposit.getIdDeposit()));
        bankDepositNameField.setText(bankDeposit.getName());
    }

    private void fillPortfolioForm(Portfolio portfolio) {
        idPortfolioField.setText(String.valueOf(portfolio.getIdPortfolio()));
        portfolioIdClientField.setText(String.valueOf(portfolio.getIdClient()));
        portfolioFormationDateField.setText(String.valueOf(portfolio.getFormationDate()));
    }

    private void fillPortfolioBankDepositForm(PortfolioBankDeposit portfolioBankDeposit) {
        portfolioBankDepositIdPortfolioField.setText(String.valueOf(portfolioBankDeposit.getIdPortfolio()));
        portfolioBankDepositIdDepositField.setText(String.valueOf(portfolioBankDeposit.getIdDeposit()));
        portfolioBankDepositTermMonthsField.setText(String.valueOf(portfolioBankDeposit.getTermMonths()));
        portfolioBankDepositInterestRateField.setText(portfolioBankDeposit.getInterestRate().toPlainString());
        portfolioBankDepositAmountField.setText(portfolioBankDeposit.getAmount().toPlainString());
    }

    private void fillPortfolioSecurityQuoteForm(PortfolioSecurityQuote portfolioSecurityQuote) {
        portfolioSecurityQuoteIdPortfolioField.setText(String.valueOf(portfolioSecurityQuote.getIdPortfolio()));
        portfolioSecurityQuoteIdSecurityQuoteField.setText(String.valueOf(portfolioSecurityQuote.getIdSecurityQuote()));
        portfolioSecurityQuoteQuantityField.setText(String.valueOf(portfolioSecurityQuote.getQuantity()));
    }

    private void clearClientForm() {
        idClientField.clear();
        idUserField.clear();
        nameField.clear();
        ownershipTypeField.clear();
        addressField.clear();
        phoneField.clear();
        clientsTable.getSelectionModel().clearSelection();
    }

    private void clearSecurityForm() {
        idSecurityField.clear();
        securityNameField.clear();
        securityTypeField.clear();
        securitiesTable.getSelectionModel().clearSelection();
    }

    private void clearQuoteForm() {
        idQuoteField.clear();
        quotePriceField.clear();
        quoteDateField.clear();
        quoteTimeField.clear();
        quotesTable.getSelectionModel().clearSelection();
    }

    private void clearSecurityQuoteForm() {
        idSecurityQuoteField.clear();
        securityQuoteIdQuoteField.clear();
        securityQuoteIdSecurityField.clear();
        securityQuotesTable.getSelectionModel().clearSelection();
    }

    private void clearBankDepositForm() {
        idDepositField.clear();
        bankDepositNameField.clear();
        bankDepositsTable.getSelectionModel().clearSelection();
    }

    private void clearPortfolioForm() {
        idPortfolioField.clear();
        portfolioIdClientField.clear();
        portfolioFormationDateField.clear();
        portfoliosTable.getSelectionModel().clearSelection();
    }

    private void clearPortfolioBankDepositForm() {
        portfolioBankDepositIdPortfolioField.clear();
        portfolioBankDepositIdDepositField.clear();
        portfolioBankDepositTermMonthsField.clear();
        portfolioBankDepositInterestRateField.clear();
        portfolioBankDepositAmountField.clear();
        portfolioBankDepositsTable.getSelectionModel().clearSelection();
    }

    private void clearPortfolioSecurityQuoteForm() {
        portfolioSecurityQuoteIdPortfolioField.clear();
        portfolioSecurityQuoteIdSecurityQuoteField.clear();
        portfolioSecurityQuoteQuantityField.clear();
        portfolioSecurityQuotesTable.getSelectionModel().clearSelection();
    }

    private void clearRegistrationForm() {
        registerLoginField.clear();
        registerPasswordField.clear();
        registerNameField.clear();
        registerOwnershipTypeField.clear();
        registerAddressField.clear();
        registerPhoneField.clear();
    }

    private void clearAccountForm() {
        accountLoginField.clear();
        accountPasswordField.clear();
    }

    private void clearUserForm() {
        userIdField.clear();
        userLoginField.clear();
        userPasswordField.clear();
        userRoleField.clear();
        usersTable.getSelectionModel().clearSelection();
    }

    private void setUserControlsEnabled(boolean enabled) {
        userLoginField.setDisable(!enabled);
        userPasswordField.setDisable(!enabled);
        userRoleField.setDisable(!enabled);
        createUserButton.setDisable(!enabled);
        deleteUserButton.setDisable(!enabled);
    }

    private void setClientControlsEnabled(boolean enabled) {
        idUserField.setDisable(!enabled);
        nameField.setDisable(!enabled);
        ownershipTypeField.setDisable(!enabled);
        addressField.setDisable(!enabled);
        phoneField.setDisable(!enabled);
        createClientButton.setDisable(!enabled);
        updateClientButton.setDisable(!enabled);
        deleteClientButton.setDisable(!enabled);
    }

    private void setSecurityControlsEnabled(boolean enabled) {
        securityNameField.setDisable(!enabled);
        securityTypeField.setDisable(!enabled);
        createSecurityButton.setDisable(!enabled);
        updateSecurityButton.setDisable(!enabled);
        deleteSecurityButton.setDisable(!enabled);
    }

    private void setQuoteControlsEnabled(boolean enabled) {
        quotePriceField.setDisable(!enabled);
        quoteDateField.setDisable(!enabled);
        quoteTimeField.setDisable(!enabled);
        createQuoteButton.setDisable(!enabled);
        updateQuoteButton.setDisable(!enabled);
        deleteQuoteButton.setDisable(!enabled);
    }

    private void setSecurityQuoteControlsEnabled(boolean enabled) {
        securityQuoteIdQuoteField.setDisable(!enabled);
        securityQuoteIdSecurityField.setDisable(!enabled);
        createSecurityQuoteButton.setDisable(!enabled);
        updateSecurityQuoteButton.setDisable(!enabled);
        deleteSecurityQuoteButton.setDisable(!enabled);
    }

    private void setBankDepositControlsEnabled(boolean enabled) {
        bankDepositNameField.setDisable(!enabled);
        createBankDepositButton.setDisable(!enabled);
        updateBankDepositButton.setDisable(!enabled);
        deleteBankDepositButton.setDisable(!enabled);
    }

    private void setPortfolioControlsEnabled(boolean enabled) {
        portfolioIdClientField.setDisable(!enabled);
        portfolioFormationDateField.setDisable(!enabled);
        createPortfolioButton.setDisable(!enabled);
        updatePortfolioButton.setDisable(!enabled);
        deletePortfolioButton.setDisable(!enabled);
    }

    private void setPortfolioBankDepositControlsEnabled(boolean enabled) {
        portfolioBankDepositIdPortfolioField.setDisable(!enabled);
        portfolioBankDepositIdDepositField.setDisable(!enabled);
        portfolioBankDepositTermMonthsField.setDisable(!enabled);
        portfolioBankDepositInterestRateField.setDisable(!enabled);
        portfolioBankDepositAmountField.setDisable(!enabled);
        createPortfolioBankDepositButton.setDisable(!enabled);
        updatePortfolioBankDepositButton.setDisable(!enabled);
        deletePortfolioBankDepositButton.setDisable(!enabled);
    }

    private void setPortfolioSecurityQuoteControlsEnabled(boolean enabled) {
        portfolioSecurityQuoteIdPortfolioField.setDisable(!enabled);
        portfolioSecurityQuoteIdSecurityQuoteField.setDisable(!enabled);
        portfolioSecurityQuoteQuantityField.setDisable(!enabled);
        createPortfolioSecurityQuoteButton.setDisable(!enabled);
        updatePortfolioSecurityQuoteButton.setDisable(!enabled);
        deletePortfolioSecurityQuoteButton.setDisable(!enabled);
    }

    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Проверка данных");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
