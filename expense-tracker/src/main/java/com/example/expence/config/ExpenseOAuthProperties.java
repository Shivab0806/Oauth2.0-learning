package com.example.expence.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.oauth2")
public record ExpenseOAuthProperties(
        String issuer,
        String clientId,
        String clientSecret) {
}
