package org.example.coursework.model;

public class RoleUser {
    private long idRole;
    private long idUser;

    public RoleUser() {
    }

    public RoleUser(long idRole, long idUser) {
        this.idRole = idRole;
        this.idUser = idUser;
    }

    public long getIdRole() {
        return idRole;
    }

    public void setIdRole(long idRole) {
        this.idRole = idRole;
    }

    public long getIdUser() {
        return idUser;
    }

    public void setIdUser(long idUser) {
        this.idUser = idUser;
    }
}
