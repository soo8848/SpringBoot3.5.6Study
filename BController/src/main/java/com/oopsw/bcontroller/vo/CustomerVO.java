package com.oopsw.bcontroller.vo;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data // 일부로 출력Response와 다르게 해줬다.
public class CustomerVO {
    private String customerId;
    private String name;
    private int point;


//    @Builder
//    public CustomerVO(String customerId, String name, int point) {
//        this.customerId = customerId;
//        this.name = name;
//        this.point = point;
//    }
}
