package com.uday.apigatewaysystem.controller;

import com.uday.apigatewaysystem.dto.ApiResponse;
import com.uday.apigatewaysystem.service.GatewayService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GatewayController {

    private final GatewayService gatewayService;

    @GetMapping("/users")
    public ApiResponse getUsers() {

        return gatewayService.getUsers();
    }

    @GetMapping("/orders")
    public ApiResponse getOrders() {

        return gatewayService.getOrders();
    }

    @GetMapping("/products")
    public ApiResponse getProducts() {

        return gatewayService.getProducts();
    }
}