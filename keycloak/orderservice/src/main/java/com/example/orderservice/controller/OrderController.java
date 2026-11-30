package com.example.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "public_endpoint";
    }

    @GetMapping("/orders")
    public String getOrders() {
        return "list_orders";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "admin_panel";
    }
}
