package com.example.webbff.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServletOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient orderWebClient(OAuth2AuthorizedClientManager authClientManager) {
        ServletOAuth2AuthorizedClientExchangeFilterFunction oAuth = new ServletOAuth2AuthorizedClientExchangeFilterFunction(authClientManager);
        oAuth.setDefaultClientRegistrationId("keycloak");
        return WebClient.builder()
                .filter(oAuth)
                .baseUrl("http://localhost:8082")
                .build();
    }
}
