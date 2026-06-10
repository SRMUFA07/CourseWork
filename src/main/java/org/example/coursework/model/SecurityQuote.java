package org.example.coursework.model;

public class SecurityQuote {
    private long idSecurityQuote;
    private long idQuote;
    private long idSecurity;

    public SecurityQuote() {
    }

    public SecurityQuote(long idSecurityQuote, long idQuote, long idSecurity) {
        this.idSecurityQuote = idSecurityQuote;
        this.idQuote = idQuote;
        this.idSecurity = idSecurity;
    }

    public long getIdSecurityQuote() {
        return idSecurityQuote;
    }

    public void setIdSecurityQuote(long idSecurityQuote) {
        this.idSecurityQuote = idSecurityQuote;
    }

    public long getIdQuote() {
        return idQuote;
    }

    public void setIdQuote(long idQuote) {
        this.idQuote = idQuote;
    }

    public long getIdSecurity() {
        return idSecurity;
    }

    public void setIdSecurity(long idSecurity) {
        this.idSecurity = idSecurity;
    }
}
