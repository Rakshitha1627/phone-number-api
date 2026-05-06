package com.belong.phonenumber.model;

public class PhoneNumber {

    private String number;
    private boolean active;

    public PhoneNumber(String number, boolean active) {
        this.number = number;
        this.active = active;
    }

    public String getNumber() {
        return number;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}