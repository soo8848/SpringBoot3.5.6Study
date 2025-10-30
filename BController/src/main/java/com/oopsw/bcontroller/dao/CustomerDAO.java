package com.oopsw.bcontroller.dao;

import com.oopsw.bcontroller.vo.CustomerVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

//@Repository
@Mapper
public interface CustomerDAO{
    List<String> getCustomers();
    CustomerVO getCustomer(String customerId);

    @Select("select name from cust_info")
    Set<String> getCustomerNames(); //중복 체크할려고 List 말고 Set 사용함.

//    @Select("""
//        SELECT c.cust_id, c.name, o.order_id, o.amount
//        FROM cust_info c
//        JOIN orders o ON c.cust_id = o.cust_id
//        WHERE c.cust_id = #{customerId}
//    """)
//    CustomerOrderVO getCustomerOrder(String customerId);

}