package com.uday.apigatewaysystem.repository;

import com.uday.apigatewaysystem.entity.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestLogRepository
        extends JpaRepository<RequestLog, Long> {
}