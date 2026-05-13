package com.uday.apigatewaysystem.service.impl;

import com.uday.apigatewaysystem.dto.ApiResponse;
import com.uday.apigatewaysystem.service.GatewayService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GatewayServiceImpl
        implements GatewayService {

    @Override
    public ApiResponse getUsers() {

        List<Map<String, Object>> users = List.of(
                Map.of(
                        "id", 1,
                        "name", "Uday Kiran"
                ),
                Map.of(
                        "id", 2,
                        "name", "Santhosh"
                ),
                Map.of(
                        "id", 3,
                        "name", "Naveen"
                )
        );

        return new ApiResponse(
                "Users fetched successfully",
                users
        );
    }

    @Override
    public ApiResponse getOrders() {

        List<Map<String, Object>> orders = List.of(
                Map.of(
                        "id", 101,
                        "product", "TV"
                ),
                Map.of(
                        "id", 102,
                        "product", "Watch"
                ),
                Map.of(
                        "id", 103,
                        "product", "Mobile"
                )
        );

        return new ApiResponse(
                "Orders fetched successfully",
                orders
        );
    }

    @Override
    public ApiResponse getProducts() {

        List<Map<String, Object>> products = List.of(
                Map.of(
                        "id", 201,
                        "name", "Mouse"
                ),
                Map.of(
                        "id", 202,
                        "name", "SSD"
                ),
                Map.of(
                        "id", 203,
                        "name", "Keyboard"
                )
        );

        return new ApiResponse(
                "Products fetched successfully",
                products
        );
    }
}