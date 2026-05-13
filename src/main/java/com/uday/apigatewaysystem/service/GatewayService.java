package com.uday.apigatewaysystem.service;

import com.uday.apigatewaysystem.dto.ApiResponse;

public interface GatewayService {

    ApiResponse getUsers();

    ApiResponse getOrders();

    ApiResponse getProducts();
}