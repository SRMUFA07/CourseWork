package org.example.coursework.model;

public class Client {
    private long idClient;
    private long idUser;
    private String name;
    private String ownershipType;
    private String address;
    private String phone;

    public Client() {
    }

    public Client(long idClient, long idUser, String name, String ownershipType, String address, String phone) {
        this.idClient = idClient;
        this.idUser = idUser;
        this.name = name;
        this.ownershipType = ownershipType;
        this.address = address;
        this.phone = phone;
    }

    public long getIdClient() {
        return idClient;
    }

    public void setIdClient(long idClient) {
        this.idClient = idClient;
    }

    public long getIdUser() {
        return idUser;
    }

    public void setIdUser(long idUser) {
        this.idUser = idUser;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnershipType() {
        return ownershipType;
    }

    public void setOwnershipType(String ownershipType) {
        this.ownershipType = ownershipType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
