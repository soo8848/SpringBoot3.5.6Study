package com.oopsw.bcontroller.dao;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CustomerDaoTests {
    @Autowired
    private CustomerDAO customerDao;

    @Test
    @Order(1)
    void isCustomerTest() {
        assertNotNull(customerDao);
    }

    @Test
    @Order(2)
    void getCustomerTest() {
        assertNotNull(customerDao.getCustomer("soo8848"));
    }

}
