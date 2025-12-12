package com.oopsw.duser.config;

import lombok.ToString;

@ToString
//class UserBuilderPatternStudy extends Object { // 내 자신 또는 부모 계열도 리턴이 가능하다.
class UserBuilderPatternStudy {
    private String name;
    private int age;
    private int point;

    // private 생성자
    private UserBuilderPatternStudy() {}

    // builder() 정적 메서드로 빌더 시작
    public static UserBuilderPatternStudy builder() {
        return new UserBuilderPatternStudy();
    }

    // 체이닝 메서드들
    public UserBuilderPatternStudy name(String name) {
        this.name = name;
        return this;
    }

    public UserBuilderPatternStudy age(int age) {
        this.age = age;
        return this;
    }

    public UserBuilderPatternStudy point(int point) {
        if (point < 0) {
            point = 0;
        }
        this.point = point;
        return this;
    }

    // build() 추가
    public UserBuilderPatternStudy build() {
        return this;
    }
}
