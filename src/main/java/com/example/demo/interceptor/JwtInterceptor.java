package com.example.demo.interceptor;

import com.example.demo.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    public JwtInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        // 放行跨域预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 获取请求头中的 Token
        String authorization = request.getHeader("Authorization");

        // 判断是否携带 Token
        if (authorization == null ||
                !authorization.startsWith("Bearer ")) {

            return unauthorized(response, "请先登录");
        }

        // 去掉 Bearer 前缀
        String token = authorization.substring(7);

        try {
            // 解析 Token，获取用户 ID
            Integer userId = jwtUtil.getUserId(token);

            // 将用户 ID 保存到当前请求中
            request.setAttribute("userId", userId);

            return true;

        } catch (Exception e) {
            return unauthorized(response, "Token无效或已过期");
        }
    }

    private boolean unauthorized(
            HttpServletResponse response,
            String message) throws Exception {

        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");

        response.getWriter().write(
                "{\"code\":401,\"message\":\""
                        + message
                        + "\",\"data\":null}"
        );

        return false;
    }
}