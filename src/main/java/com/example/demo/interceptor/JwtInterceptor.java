package com.example.demo.interceptor;

import com.example.demo.common.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 获取请求头里的Token
        String token = request.getHeader("Authorization");

        // 如果没带 Token，直接打回（返回 401 未授权）
        if (token == null || !token.startsWith("Bearer ")) {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\": 401, \"msg\": \"未登录，请先登录！\"}");
            return false; // false 代表拦截，不放行
        }

        // 3. 去掉 "Bearer " 前缀，拿到真正的 Token
        token = token.substring(7);

        try {
            // 4. 验证 Token（验证签名和是否过期）
            String username = JwtUtil.parseToken(token);
            // 5. 验证通过，把用户名存到 request 里，方便后面的 Controller 获取
            request.setAttribute("currentUser", username);
            return true; // true 代表放行
        } catch (Exception e) {
            // 解析失败（比如伪造的，或者过期的）
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\": 401, \"msg\": \"通行证无效或已过期！\"}");
            return false;
        }
    }
}
