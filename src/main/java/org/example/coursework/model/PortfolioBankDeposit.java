package org.example.coursework.model;

import java.math.BigDecimal;

public class PortfolioBankDeposit {
    private long idPortfolio;
    private long idDeposit;
    private int termMonths;
    private BigDecimal interestRate;
    private BigDecimal amount;

    public PortfolioBankDeposit() {
    }

    public PortfolioBankDeposit(long idPortfolio, long idDeposit, int termMonths, BigDecimal interestRate, BigDecimal amount) {
        this.idPortfolio = idPortfolio;
        this.idDeposit = idDeposit;
        this.termMonths = termMonths;
        this.interestRate = interestRate;
        this.amount = amount;
    }

    public long getIdPortfolio() {
        return idPortfolio;
    }

    public void setIdPortfolio(long idPortfolio) {
        this.idPortfolio = idPortfolio;
    }

    public long getIdDeposit() {
        return idDeposit;
    }

    public void setIdDeposit(long idDeposit) {
        this.idDeposit = idDeposit;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(int termMonths) {
        this.termMonths = termMonths;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
