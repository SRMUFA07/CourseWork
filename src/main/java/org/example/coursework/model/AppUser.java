package org.example.coursework.model;

public class AppUser {
    private long idUser;
    private String login;
    private String passwordHash;

    public AppUser() {
    }

    public AppUser(long idUser, String login, String passwordHash) {
        this.idUser = idUser;
        this.login = login;
        this.passwordHash = passwordHash;
    }

    public long getIdUser() {
        return idUser;
    }

    public void setIdUser(long idUser) {
        this.idUser = idUser;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
