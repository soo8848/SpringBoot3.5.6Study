package com.oopsw.cjpa.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class TeacherRepositoryTest {
    @Autowired
    TeacherRepository teacherRepository;

    @Test
    void addTeacher() {
        log.info(String.valueOf(teacherRepository.save(Teachers.builder()
                .name("이순신")
                .build())));
    }


    @Test
    void findAll() throws JsonProcessingException {
        List<Teachers> teachers = teacherRepository.findAll();
        log.info(teachers.toString());
        log.info("객체 JSON: {}", new ObjectMapper().writeValueAsString(teachers));
    }

    @Test
    void updateName() {
        Teachers t1 = teacherRepository.findById(1L).get();
        if(t1 != null){
        teacherRepository.save(t1.builder()
                .id(t1.getId())
                .name("soo8848")
                .build());
        }
    }

    @Test
    void updateName2() {
        Teachers t1 = teacherRepository.save(Teachers.builder().id(1L).name("이순신").build());
    }

    @Test
    void DeleteTeacher() {
        teacherRepository.deleteById(1L);
    }

}