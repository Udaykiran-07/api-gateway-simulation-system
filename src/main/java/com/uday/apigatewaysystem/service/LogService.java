package com.uday.apigatewaysystem.service;

import com.uday.apigatewaysystem.entity.RequestLog;

import java.util.List;

public interface LogService {

    List<RequestLog> getAllLogs();
}