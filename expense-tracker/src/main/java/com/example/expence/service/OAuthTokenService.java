package com.example.expence.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import com.example.expence.config.ExpenseOAuthProperties;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OAuthTokenService {

    private final RestClient restClient;
    private final ExpenseOAuthProperties properties;

    public OAuthTokenService(RestClient restClient, ExpenseOAuthProperties properties) {
        this.restClient = restClient;
        this.properties = properties;
    }

    public String getOauthAccessToken() {

        MultiValueMap<String, String> body =
                new LinkedMultiValueMap<>();

        body.add("grant_type", "client_credentials");
        body.add("scope", "account.read");

        Map response = restClient.post()
                .uri(properties.issuer() + "/oauth2/token")
                .headers(headers -> headers.setBasicAuth(
                        properties.clientId(),
                        properties.clientSecret()
                ))
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(body)
                .retrieve()
                .body(Map.class);

        if (response == null || response.get("access_token") == null) {
            throw new IllegalStateException("Access token not found");
        }

        return response.get("access_token").toString();
    }
}