package com.example.webbff.controller;


import com.example.webbff.service.OrderSerivceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WebBffController {

    private final OrderSerivceClient orderSerivceClient;

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal OAuth2User user) {
        return user.getAttributes();
    }

    @GetMapping("/orders")
    public String getOrders() {
        return orderSerivceClient.getOrders();
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return orderSerivceClient.getAdminRequest();
    }
}
