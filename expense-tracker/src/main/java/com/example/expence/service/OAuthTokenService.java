package com.example.expence.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OAuthTokenService {

    @Autowired
    private RestClient restClient;

    @Value("${spring.security.oauth2.client.registration.banking.client-id}")
    private String clientId;

    @Value("${spring.security.oauth2.client.registration.banking.client-secret}")
    private String clientSecret;

    @Value("${OAUTH2_ISSUER:http://localhost:9000}")
    private String issuer;

    public String getOauthAccessToken() {

        MultiValueMap<String, String> body =
                new LinkedMultiValueMap<>();

        body.add("grant_type", "client_credentials");
        body.add("scope", "account.read");

        Map response = restClient.post()
                .uri(issuer + "/oauth2/token")
                .headers(headers -> headers.setBasicAuth(
                        clientId,
                        clientSecret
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