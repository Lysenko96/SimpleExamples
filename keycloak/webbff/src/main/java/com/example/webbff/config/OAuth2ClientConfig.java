package com.example.webbff.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;

@Configuration
public class OAuth2ClientConfig {

    @Bean
    public ClientRegistrationRepository clientRegistrationRepository() {
        ClientRegistration keycloak = ClientRegistration.withRegistrationId("keycloak")
                .clientId("web-bff")
                .clientSecret("nQRw6cIldMhyMLNl1KVAFUieRJyOz0A2aaQfqby1qNt8N5VqiRYqHEXRUFwNk0714qqxQQQrfl1kToXfUGhwKJ")
                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .redirectUri("http://localhost:8083/login/oauth2/code/keycloak")
                .scope("openid", "profile", "email")
                .authorizationUri("http://localhost:8081/realms/demo/protocol/openid-connect/auth")
                .tokenUri("http://localhost:8081/realms/demo/protocol/openid-connect/token")
                .userInfoUri("http://localhost:8081/realms/demo/protocol/openid-connect/userinfo")
                .jwkSetUri("http://localhost:8081/realms/demo/protocol/openid-connect/certs")
                .issuerUri("http://localhost:8081/realms/demo")
                .userNameAttributeName("preferred_username")
                .clientName("keycloak")
                .clientSettings(ClientRegistration.ClientSettings.builder()
                        .requireProofKey(true)
                        .build())
                .build();

        return new InMemoryClientRegistrationRepository(keycloak);
    }
}
