package com.belong.phonenumber.model;

import java.util.List;

public class Customer {

    // customer id
    private int id;

    // list of phone numbers linked to this customer
    private List<PhoneNumber> phoneNumbers;

    // constructor to initialize customer data
    public Customer(int id, List<PhoneNumber> phoneNumbers) {
        this.id = id;
        this.phoneNumbers = phoneNumbers;
    }

    // get customer id
    public int getId() {
        return id;
    }

    // get customer's phone numbers
    public List<PhoneNumber> getPhoneNumbers() {
        return phoneNumbers;
    }
}