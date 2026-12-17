package com.example.demo.controller;

import com.example.demo.common.JwtUtil;
import com.example.demo.common.Result;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user){
        // 调用 Service，把用户名和明文密码传进去
        userService.register(user.getUsername(), user.getPassword());
        return Result.success("注册成功！");
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody User user){
        // 调用 Service 验证密码
        User loginUser = userService.login(user.getUsername(), user.getPassword());

        // 验证成功，发通行证（Token）
        String token = JwtUtil.generateToken(loginUser.getUsername());

        // 把 Token 和 用户信息 一起打包返回给前端
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userInfo", loginUser);

        return Result.success(data);
    }

    // 查看现在的账号
    @GetMapping("/me")
    public Result<Object> me(HttpServletRequest request) {
        // 从拦截器塞进去的 request 里拿出来
        String currentUser = (String) request.getAttribute("currentUser");
        return Result.success((Object) currentUser);
    }
}
