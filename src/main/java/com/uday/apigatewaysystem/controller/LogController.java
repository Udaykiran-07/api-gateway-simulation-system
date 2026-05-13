package com.uday.apigatewaysystem.controller;

import com.uday.apigatewaysystem.entity.RequestLog;
import com.uday.apigatewaysystem.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogController {

    private final LogService logService;

    @GetMapping
    public List<RequestLog> getAllLogs() {

        return logService.getAllLogs();
    }
}