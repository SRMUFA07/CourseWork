package org.example.coursework.service;

import org.example.coursework.dao.BankDepositDao;
import org.example.coursework.model.BankDeposit;

import java.sql.SQLException;
import java.util.List;

public class BankDepositService {
    private final BankDepositDao bankDepositDao;

    public BankDepositService() {
        this(new BankDepositDao());
    }

    public BankDepositService(BankDepositDao bankDepositDao) {
        this.bankDepositDao = bankDepositDao;
    }

    public List<BankDeposit> findAll(UserSession session) throws SQLException {
        requireAuthorized(session);
        return bankDepositDao.findAll();
    }

    public long create(UserSession session, BankDeposit bankDeposit) throws SQLException {
        requireAdmin(session);
        validateBankDeposit(bankDeposit);
        trimBankDeposit(bankDeposit);
        return bankDepositDao.create(bankDeposit);
    }

    public boolean update(UserSession session, BankDeposit bankDeposit) throws SQLException {
        requireAdmin(session);
        validateBankDeposit(bankDeposit);
        trimBankDeposit(bankDeposit);
        return bankDepositDao.update(bankDeposit);
    }

    public boolean delete(UserSession session, long idDeposit) throws SQLException {
        requireAdmin(session);
        return bankDepositDao.deleteById(idDeposit);
    }

    public boolean canManageBankDeposits(UserSession session) {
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
            throw new SecurityException("Управлять банковскими депозитами может только администратор.");
        }
    }

    private void validateBankDeposit(BankDeposit bankDeposit) {
        if (bankDeposit.getName() == null || bankDeposit.getName().isBlank()) {
            throw new IllegalArgumentException("Название банковского депозита не должно быть пустым.");
        }
    }

    private void trimBankDeposit(BankDeposit bankDeposit) {
        bankDeposit.setName(bankDeposit.getName().trim());
    }
}
