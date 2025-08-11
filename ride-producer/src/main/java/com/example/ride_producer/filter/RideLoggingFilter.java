package com.example.ride_producer.filter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Date;

@Component
public class RideLoggingFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String amount = request.getParameter("fare");
        String ip = request.getRemoteAddr();
        System.out.println("[" + new Date() + "] Request from IP: " + ip + " | Fare: Rs." + amount);
        filterChain.doFilter(request, response);
    }
}