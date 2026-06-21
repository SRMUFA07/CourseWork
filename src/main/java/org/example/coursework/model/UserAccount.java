package org.example.coursework.model;

public class UserAccount {
    private long idUser;
    private String login;
    private String roles;

    public UserAccount() {
    }

    public UserAccount(long idUser, String login, String roles) {
        this.idUser = idUser;
        this.login = login;
        this.roles = roles;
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

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }
}
