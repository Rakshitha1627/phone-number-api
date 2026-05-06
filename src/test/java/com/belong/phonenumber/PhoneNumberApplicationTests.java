package com.belong.phonenumber;

import com.belong.phonenumber.service.PhoneNumberService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PhoneNumberApplicationTests {

    PhoneNumberService service = new PhoneNumberService();

    @Test
    void testGetAllPhoneNumbers() {
        assertEquals(3, service.getAllPhoneNumbers().size());
    }

    @Test
    void testActivatePhoneNumber() {
        boolean result = service.activatePhoneNumber("1234567890");
        assertTrue(result);
    }

    @Test
    void testInvalidPhoneNumber() {
        boolean result = service.activatePhoneNumber("0000000000");
        assertFalse(result);
    }
}