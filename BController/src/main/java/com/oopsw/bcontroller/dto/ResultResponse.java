package com.oopsw.bcontroller.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
//@NoArgsConstructor // 생성자가 private라 안되는거.
public class ResultResponse {
    private String result = "실패했습니다.";
}
