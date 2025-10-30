package com.oopsw.bcontroller.dao;

import com.oopsw.bcontroller.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CustomerDaoTests {
    @Autowired
    private CustomerDAO customerDao;

    @Autowired
    private CustomerService customerService;

    @Test
//    @Order(1)
    void isCustomerTest() {
        assertNotNull(customerDao);
    }

    @Test
//    @Order(2)
    void getCustomerTest() {
//        assertNotNull(customerDao.getCustomer("soo8848"));
//        log.info(String.valueOf(customerDao.getCustomer("soo8848")));
        log.info(String.valueOf(customerService.getCustomer("soo8848")));
    }

    @Test
    void getCustomersTest() {
        log.info(String.valueOf(customerService.getCustomers()));
    }

    @Test
    void getCustomerNamesTest() {
        System.out.println(customerDao.getCustomerNames());
    }

}
