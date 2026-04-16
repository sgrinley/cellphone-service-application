package com.pluralsight;

public class CellPhone {
//    Properties for cellphone objects
    private int serialNumber;
    private String model;
    private String phoneNumber;
    private String owner;
    private String carrier;

    //    Constructor
    public CellPhone(int serialNumber, String model, String phoneNumber, String owner, String carrier) {
        this.serialNumber = serialNumber;
        this.model = model;
        this.phoneNumber = phoneNumber;
        this.owner = owner;
        this.carrier = carrier;
    }
        //  Create Getters & Setters
    public int getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

}
