package com.example.demo.service;

import cn.hutool.crypto.SecureUtil;
import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    // 用户注册
    public boolean register(String username, String rawPassword) {
        // 第一步：检查用户是否已存在
        User existUser = userMapper.findByUsername(username);
        if (existUser != null) {
            throw new RuntimeException("用户名已被注册！");
        }
        // 第二步：密码加密
        String encryptedPassword = SecureUtil.md5(rawPassword);
        // 第三步：保存到数据库
        User user = new User();
        user.setUsername(username);
        user.setPassword(encryptedPassword); // 存进去的是加密后的乱码
        user.setNickname("新用户_" + username);

        userMapper.insertUser(user); // 注意：这里需要去 Mapper 里加个插入方法（已加）
        return true;
    }

    // 登录功能
    public User login(String username, String rawPassword) {
        // 第一步：去数据库把这个人查出来
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在！");
        }
        // 第二步：把前端传来的明文密码，用同样的方法加密
        String encryptedPassword = SecureUtil.md5(rawPassword);
        // 第三步：比对加密后的密码和数据库里的密码
        if (!user.getPassword().equals(encryptedPassword)) {
            throw new RuntimeException("密码错误！");
        }
        // 第四步：登录成功！为了安全，把密码清空再返回给前端
        user.setPassword(null);
        return user;
    }
}
