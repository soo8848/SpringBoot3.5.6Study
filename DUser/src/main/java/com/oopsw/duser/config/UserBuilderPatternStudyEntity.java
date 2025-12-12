package com.oopsw.duser.config;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class UserBuilderPatternStudyEntity {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private int age;
}
