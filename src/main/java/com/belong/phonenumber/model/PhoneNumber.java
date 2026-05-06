package com.belong.phonenumber.model;

public class PhoneNumber {

    private String number; // phone number value
    private boolean active; // status of the number

    public PhoneNumber(String number, boolean active) {
        this.number = number; // initialize number
        this.active = active; // initialize status
    }

    public String getNumber() {
        return number; // return phone number
    }

    public boolean isActive() {
        return active; // return status
    }

    public void setActive(boolean active) {
        this.active = active; // update status
    }
}