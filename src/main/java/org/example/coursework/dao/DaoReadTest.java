package org.example.coursework.dao;

import org.example.coursework.model.AppUser;
import org.example.coursework.model.Client;
import org.example.coursework.model.Role;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class DaoReadTest {
    public static void main(String[] args) {
        AppUserDao appUserDao = new AppUserDao();
        RoleDao roleDao = new RoleDao();
        ClientDao clientDao = new ClientDao();

        try {
            Optional<AppUser> admin = appUserDao.findByLogin("admin");
            System.out.println("Admin exists: " + admin.isPresent());

            if (admin.isPresent()) {
                List<Role> roles = roleDao.findByUserId(admin.get().getIdUser());
                System.out.println("Admin roles: " + roles.size());
            }

            List<Client> clients = clientDao.findAll();
            System.out.println("Clients found: " + clients.size());
        } catch (SQLException exception) {
            System.err.println("DAO read test failed.");
            System.err.println(exception.getMessage());
        }
    }
}
