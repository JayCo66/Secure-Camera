package com.example.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class CameraSecurityFilter extends OncePerRequestFilter {

    private final String SHARED_SECRET = "MY_SUPER_SECRET_KEY_123";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        if (request.getRequestURI().equals("/api/camera/stream")) {
            String clientSignature = request.getHeader("X-Signature");
            String timestamp = request.getHeader("X-Timestamp");

            try {
                // สร้าง Signature ฝั่ง Server เพื่อเปรียบเทียบ (ป้องกัน Replay Attack ด้วย Timestamp)
                String expectedSignature = HmacUtils.calculateHMAC(timestamp, SHARED_SECRET);

                if (clientSignature != null && clientSignature.equals(expectedSignature)) {
                    filterChain.doFilter(request, response); // อนุญาตให้ผ่าน
                } else {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Unauthorized: Invalid HMAC Signature");
                }
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        } else {
            filterChain.doFilter(request, response);
        }
    }
}