package com.oopsw.bcontroller.mapper;

import com.oopsw.bcontroller.vo.UserVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    List<UserVo> findAll();
    UserVo findById(int id);
}
