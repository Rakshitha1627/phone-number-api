package com.belong.phonenumber.controller;

import com.belong.phonenumber.model.PhoneNumber;
import com.belong.phonenumber.service.PhoneNumberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PhoneNumberController {


    private final PhoneNumberService service;


    public PhoneNumberController(PhoneNumberService service) {
        this.service = service;
    }


    @GetMapping("/phone-numbers")
    public List<PhoneNumber> getAllPhoneNumbers() {
        return service.getAllPhoneNumbers();
    }


    @GetMapping("/customers/{customerId}/phone-numbers")
    public List<PhoneNumber> getPhoneNumbersByCustomerId(@PathVariable int customerId) {
        return service.getPhoneNumbersByCustomerId(customerId);
    }


    @PostMapping("/phone-numbers/{number}/activate")
    public String activatePhoneNumber(@PathVariable String number) {
        boolean isActivated = service.activatePhoneNumber(number);

        return isActivated
                ? "Phone number activated successfully"
                : "Phone number not found";
    }
}