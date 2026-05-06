package com.belong.phonenumber.service;

import com.belong.phonenumber.model.Customer;
import com.belong.phonenumber.model.PhoneNumber;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class PhoneNumberService {

    private List<Customer> customers = new ArrayList<>(); // in-memory data

    public PhoneNumberService() {
        customers.add(new Customer(1, Arrays.asList(
                new PhoneNumber("1234567890", false),
                new PhoneNumber("1234567891", true)
        )));

        customers.add(new Customer(2, Arrays.asList(
                new PhoneNumber("9876543210", false)
        )));
    }

    public List<PhoneNumber> getAllPhoneNumbers() {
        List<PhoneNumber> allNumbers = new ArrayList<>();

        for (Customer customer : customers) {
            allNumbers.addAll(customer.getPhoneNumbers());
        }

        return allNumbers;
    }

    public List<PhoneNumber> getPhoneNumbersByCustomerId(int customerId) {
        for (Customer customer : customers) {
            if (customer.getId() == customerId) {
                return customer.getPhoneNumbers();
            }
        }
        return new ArrayList<>();
    }

    public boolean activatePhoneNumber(String number) {
        for (Customer customer : customers) {
            for (PhoneNumber phone : customer.getPhoneNumbers()) {
                if (phone.getNumber().equals(number)) {
                    phone.setActive(true);
                    return true;
                }
            }
        }
        return false;
    }
}