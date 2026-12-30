package com.example.oauth;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "oauth2")
public record OAuth2Properties(
        String issuer,
        Signing signing,
        Credentials admin,
        Credentials user,
        Clients clients) {

    public record Signing(
            String privateKeyBase64,
            String publicKeyBase64,
            String keyId) {
    }

    public record Credentials(
            String username,
            String password) {
    }

    public record Clients(
            Client expense,
            Client user) {
    }

    public record Client(
            String id,
            String secret,
            String redirectUri) {
    }
}
