package com.example.demo.mapper;

import com.example.demo.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    // 根据用户名查用户（登录的时候用）
    User findByUsername(@Param("username") String username);
    int insertUser(User user);
}
