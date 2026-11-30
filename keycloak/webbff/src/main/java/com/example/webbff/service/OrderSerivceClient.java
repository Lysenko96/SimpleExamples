package com.example.webbff.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class OrderSerivceClient {

    private final WebClient webClient;

    public String getOrders() {
        return webClient.get()
                .uri("/api/orders")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public String getAdminRequest() {
        return webClient.get()
                .uri("/api/admin")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
