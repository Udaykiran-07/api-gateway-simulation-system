package com.uday.apigatewaysystem.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyFilter
        extends OncePerRequestFilter {

    private static final String API_KEY =
            "kiran123";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        if (path.contains("/swagger-ui") ||
                path.contains("/v3/api-docs")) {

            filterChain.doFilter(request, response);
            return;
        }

        String apiKey =
                request.getHeader("X-API-KEY");

        if (apiKey == null ||
                !apiKey.equals(API_KEY)) {

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            response.setContentType(
                    "application/json"
            );

            response.getWriter().write("""
                {
                  "message": "Invalid or Missing API Key"
                }
                """);

            return;
        }

        filterChain.doFilter(request, response);
    }
}