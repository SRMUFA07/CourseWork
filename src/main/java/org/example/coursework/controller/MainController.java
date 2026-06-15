package org.example.coursework.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.coursework.model.Client;
import org.example.coursework.model.Role;
import org.example.coursework.service.AccountService;
import org.example.coursework.service.AuthService;
import org.example.coursework.service.ClientService;
import org.example.coursework.service.RegistrationService;
import org.example.coursework.service.UserSession;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainController {
    private final AuthService authService = new AuthService();
    private final ClientService clientService = new ClientService();
    private final RegistrationService registrationService = new RegistrationService();
    private final AccountService accountService = new AccountService();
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
        configureClientTable();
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
                loadClients();
                showLoggedInState();
                return;
            }

            statusLabel.setText("Неверный логин или пароль.");
        } catch (SQLException exception) {
            currentSession = null;
            clientsTable.getItems().clear();
            clearClientForm();
            showLoggedOutState();
            statusLabel.setText("Ошибка подключения к базе данных.");
        }
    }

    @FXML
    private void handleLogout() {
        currentSession = null;
        passwordField.clear();
        clientsTable.getItems().clear();
        clearClientForm();
        clearAccountForm();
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
            long idClient = parseLong(idClientField.getText(), "ID клиента");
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

    private void showLoggedInState() {
        loginField.setDisable(true);
        passwordField.setDisable(true);
        loginButton.setDisable(true);
        logoutButton.setDisable(false);
        clientsTable.setDisable(false);

        String roles = currentSession.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.joining(", "));

        userLabel.setText("Пользователь: " + currentSession.getUser().getLogin());
        rolesLabel.setText("Роли: " + roles);
        statusLabel.setText("Авторизация выполнена.");
        accountLoginField.setText(currentSession.getUser().getLogin());
        accountPasswordField.clear();
        updateAccountButton.setDisable(false);
        accountLoginField.setDisable(false);
        accountPasswordField.setDisable(false);
        setClientControlsEnabled(clientService.canManageClients(currentSession));
    }

    private void showLoggedOutState() {
        loginField.setDisable(false);
        passwordField.setDisable(false);
        loginButton.setDisable(false);
        logoutButton.setDisable(true);
        clientsTable.setDisable(true);
        setClientControlsEnabled(false);

        userLabel.setText("Пользователь: не выполнен вход");
        rolesLabel.setText("Роли: -");
        statusLabel.setText("Введите логин и пароль.");
        clearAccountForm();
        updateAccountButton.setDisable(true);
        accountLoginField.setDisable(true);
        accountPasswordField.setDisable(true);
    }

    private void loadClients() throws SQLException {
        List<Client> clients = clientService.findAvailableClients(currentSession);
        clientsTable.getItems().setAll(clients);
    }

    private Client readClientFromForm(boolean requireIdClient) {
        long idClient = 0;
        if (requireIdClient) {
            idClient = parseLong(idClientField.getText(), "ID клиента");
        }

        long idUser = parseLong(idUserField.getText(), "ID пользователя");
        return new Client(
                idClient,
                idUser,
                nameField.getText(),
                ownershipTypeField.getText(),
                addressField.getText(),
                phoneField.getText()
        );
    }

    private long parseLong(String value, String fieldName) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " должен быть числом.");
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

    private void clearClientForm() {
        idClientField.clear();
        idUserField.clear();
        nameField.clear();
        ownershipTypeField.clear();
        addressField.clear();
        phoneField.clear();
        clientsTable.getSelectionModel().clearSelection();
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

    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Проверка данных");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
