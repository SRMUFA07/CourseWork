package org.example.coursework.model;

import java.time.LocalDate;

public class Portfolio {
    private long idPortfolio;
    private long idClient;
    private LocalDate formationDate;

    public Portfolio() {
    }

    public Portfolio(long idPortfolio, long idClient, LocalDate formationDate) {
        this.idPortfolio = idPortfolio;
        this.idClient = idClient;
        this.formationDate = formationDate;
    }

    public long getIdPortfolio() {
        return idPortfolio;
    }

    public void setIdPortfolio(long idPortfolio) {
        this.idPortfolio = idPortfolio;
    }

    public long getIdClient() {
        return idClient;
    }

    public void setIdClient(long idClient) {
        this.idClient = idClient;
    }

    public LocalDate getFormationDate() {
        return formationDate;
    }

    public void setFormationDate(LocalDate formationDate) {
        this.formationDate = formationDate;
    }
}
