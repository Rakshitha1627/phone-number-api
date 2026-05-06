package com.belong.phonenumber.model;

import java.util.List;

public class Customer {


    private int id;


    private List<PhoneNumber> phoneNumbers;


    public Customer(int id, List<PhoneNumber> phoneNumbers) {
        this.id = id;
        this.phoneNumbers = phoneNumbers;
    }


    public int getId() {
        return id;
    }


    public List<PhoneNumber> getPhoneNumbers() {
        return phoneNumbers;
    }
}