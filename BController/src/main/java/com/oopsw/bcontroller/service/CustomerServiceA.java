package com.oopsw.bcontroller.service;

import com.oopsw.bcontroller.dao.CustomerDAO;
import com.oopsw.bcontroller.vo.CustomerVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceA implements CustomerService {
    @Autowired
    private CustomerDAO dao;

    public CustomerServiceA() {
        System.out.println("CustomerServiceA()");
    }

    public List<String> getCustomers() {
        return dao.getCustomers();
    }

    @Override
    public CustomerVO getCustomer(String customerId) {
        //dao 호출하는 코드
        CustomerVO vo = dao.getCustomer(customerId);
        if(vo != null) {
            vo.setCustomerId(customerId);
        }
        return vo;
//        return  dao.getCustomer(customerId);
//        return new CustomerVO(customerId,"soo848" ,100);
//        return CustomerVO.builder().customerId(customerId).name("soo8848").point(500).build();
    }
}
