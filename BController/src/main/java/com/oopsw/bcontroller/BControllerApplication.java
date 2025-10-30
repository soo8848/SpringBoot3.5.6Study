package com.oopsw.bcontroller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class BControllerApplication {
    public static void main(String[] args) {
//        System.out.println("스프링시작");
        log.info("스프링시작",BControllerApplication.class); //this 대신 클래스의 타입을 표현해주고 싶을떄 .class
        SpringApplication.run(BControllerApplication.class, args);
//        System.out.println("정상종료");
        log.info("스프링종료",BControllerApplication.class);
    }

}
