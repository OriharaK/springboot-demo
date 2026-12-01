package com.example.demo.common;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;

public class JwtUtil {
    // 签名密钥
    private static final String SECRET = "my_secret_key_123456";
    // 过期时间，这里设置24小时
    private static final long EXPIRATION = 24 * 60 * 60 * 1000;

    // 生成 Token（发通行证）
    public static String generateToken(String username) {
        return Jwts.builder()
                // setSubject把用户名塞进 Payload 的 "sub" 字段里
                .setSubject(username)
                // setIssuedAt塞入当前签发时间
                .setIssuedAt(new Date())
                // setExpiration塞入过期时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                // signWith用 SECRET 暗号和 HS256 算法，对前面这一堆东西进行盖章（签名）
                .signWith(SignatureAlgorithm.HS256, SECRET)
                // compact把头部、载荷、签名拼成最终的字符串 "xxx.yyy.zzz"
                .compact();
    }

    // 解析 Token（查通行证），如果解析失败（比如过期或伪造）会抛异常
    public static String parseToken(String token) {
        // Jwts.parser()拿出验伪机器
        Claims claims = Jwts.parser()
                // setSigningKey告诉机器密钥是 SECRET
                .setSigningKey(SECRET)
                // parseClaimsJws验算，如果签名不对、过期了，这里会直接抛出异常
                .parseClaimsJws(token)
                .getBody(); // 验算通过，把 Payload 里的数据拿出来
        // 把里面的用户名提取出来返回
        return claims.getSubject();
    }
}
