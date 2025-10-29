package com.oopsw.bcontroller.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CustomerServiceTests {
    @Autowired
    CustomerService customerService;

    @Test
    public void testGetCustomer() {
        System.out.println(customerService.getCustomer("c001"));
    }
}
