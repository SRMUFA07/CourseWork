package org.example.coursework.model;

public class BankDeposit {
    private long idDeposit;
    private String name;

    public BankDeposit() {
    }

    public BankDeposit(long idDeposit, String name) {
        this.idDeposit = idDeposit;
        this.name = name;
    }

    public long getIdDeposit() {
        return idDeposit;
    }

    public void setIdDeposit(long idDeposit) {
        this.idDeposit = idDeposit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
