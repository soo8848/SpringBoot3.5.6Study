package com.oopsw.bcontroller.controller;

import com.oopsw.bcontroller.dto.CustomerResponse;
import com.oopsw.bcontroller.service.CustomerService;
import com.oopsw.bcontroller.vo.CustomerVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor //필수 -상속, 생성자 // 인터페이스 구현 클래스가 여러개면 찾아가는 옵션을 넣어줘야됨.
public class CustomerRestController {
//  @Qualifier("customerServiceImpl")
    private final CustomerService customerService; //final 싱글톤 강조~ // final 값을 바꿀 수 없음 -> 1번만 초기화해라.
    // ㄴ customerServicelmpl
    // 특증 고객의 정보를 확인할려고 한다. api/customer?customerId=soo8848
    // 뭐로 넘길것이냐 view or json
    @GetMapping("api/customer/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String customerId) {
        //Service
//        CustomerService customerService = new CustomerServiceImpl();
        CustomerVO customerVO = customerService.getCustomer(customerId);
        if(customerVO == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        CustomerResponse response = CustomerResponse.builder()
                .customerId(customerVO.getCustomerId())
                .name(customerVO.getName())
                .point(customerVO.getPoint())
                .build();


//        return ResponseEntity.status(506).body(null); // 이미 정해진 상태코드 말고 다른거 설정해서 팀내의 사용자 정의 상태코드 만들어 보기.
        return ResponseEntity.status(200).body(response); // .body(null)로 넘겨도 되는구나~
    }

    @GetMapping("api/customers")
    public ResponseEntity<List<String>> getCustomers() {
        return ResponseEntity.status(200).body(customerService.getCustomers());
    }
}
