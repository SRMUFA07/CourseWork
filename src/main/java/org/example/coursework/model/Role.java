package org.example.coursework.model;

public class Role {
    private long idRole;
    private String name;

    public Role() {
    }

    public Role(long idRole, String name) {
        this.idRole = idRole;
        this.name = name;
    }

    public long getIdRole() {
        return idRole;
    }

    public void setIdRole(long idRole) {
        this.idRole = idRole;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
