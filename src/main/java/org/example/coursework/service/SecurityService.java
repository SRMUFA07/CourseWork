package org.example.coursework.service;

import org.example.coursework.dao.SecurityDao;
import org.example.coursework.model.Security;

import java.sql.SQLException;
import java.util.List;

public class SecurityService {
    private final SecurityDao securityDao;

    public SecurityService() {
        this(new SecurityDao());
    }

    public SecurityService(SecurityDao securityDao) {
        this.securityDao = securityDao;
    }

    public List<Security> findAll(UserSession session) throws SQLException {
        requireAuthorized(session);
        return securityDao.findAll();
    }

    public long create(UserSession session, Security security) throws SQLException {
        requireAdmin(session);
        validateSecurity(security);
        trimSecurity(security);
        return securityDao.create(security);
    }

    public boolean update(UserSession session, Security security) throws SQLException {
        requireAdmin(session);
        validateSecurity(security);
        trimSecurity(security);
        return securityDao.update(security);
    }

    public boolean delete(UserSession session, long idSecurity) throws SQLException {
        requireAdmin(session);
        return securityDao.deleteById(idSecurity);
    }

    public boolean canManageSecurities(UserSession session) {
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
            throw new SecurityException("Управлять ценными бумагами может только администратор.");
        }
    }

    private void validateSecurity(Security security) {
        if (isBlank(security.getName()) || isBlank(security.getType())) {
            throw new IllegalArgumentException("Заполните все поля ценной бумаги.");
        }
    }

    private void trimSecurity(Security security) {
        security.setName(security.getName().trim());
        security.setType(security.getType().trim());
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
