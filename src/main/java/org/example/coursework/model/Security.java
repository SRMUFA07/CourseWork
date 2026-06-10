package org.example.coursework.model;

public class Security {
    private long idSecurity;
    private String name;
    private String type;

    public Security() {
    }

    public Security(long idSecurity, String name, String type) {
        this.idSecurity = idSecurity;
        this.name = name;
        this.type = type;
    }

    public long getIdSecurity() {
        return idSecurity;
    }

    public void setIdSecurity(long idSecurity) {
        this.idSecurity = idSecurity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
