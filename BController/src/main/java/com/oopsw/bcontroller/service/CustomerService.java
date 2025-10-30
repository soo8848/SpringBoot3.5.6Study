package com.oopsw.bcontroller.service;

import com.oopsw.bcontroller.vo.CustomerVO;

import java.util.List;

// 인터페이스를 만든이유: 아직 어떤 DBMS 구현 결정X - 초기에 추상적인 요구사항 때문에 구현을 결정 할 수 없을때. 인터페이스를 만들었고 클래스가 여러개 나왔다. 그래서 유연성 있는 프로젝트를 만들 수 있게 되었다.
public interface CustomerService {
    CustomerVO getCustomer(String customerId);
    List<String> getCustomers();
}
