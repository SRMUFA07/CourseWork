package org.example.coursework.model;

public class PortfolioSecurityQuote {
    private long idPortfolio;
    private long idSecurityQuote;
    private int quantity;

    public PortfolioSecurityQuote() {
    }

    public PortfolioSecurityQuote(long idPortfolio, long idSecurityQuote, int quantity) {
        this.idPortfolio = idPortfolio;
        this.idSecurityQuote = idSecurityQuote;
        this.quantity = quantity;
    }

    public long getIdPortfolio() {
        return idPortfolio;
    }

    public void setIdPortfolio(long idPortfolio) {
        this.idPortfolio = idPortfolio;
    }

    public long getIdSecurityQuote() {
        return idSecurityQuote;
    }

    public void setIdSecurityQuote(long idSecurityQuote) {
        this.idSecurityQuote = idSecurityQuote;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
