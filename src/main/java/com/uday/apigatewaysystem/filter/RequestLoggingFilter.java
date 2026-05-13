package com.uday.apigatewaysystem.filter;

import com.uday.apigatewaysystem.entity.RequestLog;
import com.uday.apigatewaysystem.repository.RequestLogRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class RequestLoggingFilter
        extends OncePerRequestFilter {

    private final RequestLogRepository requestLogRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String requestPath =
                request.getRequestURI();

        String method =
                request.getMethod();

        LocalDateTime timestamp =
                LocalDateTime.now();

        filterChain.doFilter(request, response);

        Integer status =
                response.getStatus();

        RequestLog requestLog =
                RequestLog.builder()
                        .requestPath(requestPath)
                        .method(method)
                        .timestamp(timestamp)
                        .status(status)
                        .build();

        requestLogRepository.save(requestLog);
    }
}