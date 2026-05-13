package com.uday.apigatewaysystem.service.impl;

import com.uday.apigatewaysystem.entity.RequestLog;
import com.uday.apigatewaysystem.repository.RequestLogRepository;
import com.uday.apigatewaysystem.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LogServiceImpl
        implements LogService {

    private final RequestLogRepository requestLogRepository;

    @Override
    public List<RequestLog> getAllLogs() {

        return requestLogRepository.findAll();
    }
}