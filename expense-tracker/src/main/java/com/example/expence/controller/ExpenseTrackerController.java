package com.example.expence.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("api/tracke")
public class ExpenseTrackerController {

    @Autowired
    private RestClient restClient;

    @GetMapping("bank-balance")
    public String getBalance() {

        String response = restClient.get().uri("http://localhost:8081/api/bank/balance")
                .retrieve()
                .body(String.class);

        return "Fetched from Banking Service: " + response;

    }

    @GetMapping("user-balance")
    public String getUserBalance(
            @RegisteredOAuth2AuthorizedClient("banking-user")
            OAuth2AuthorizedClient authorizedClient) {

        String accessToken = authorizedClient.getAccessToken().getTokenValue();

        String response = RestClient.create()
                .get()
                .uri("http://localhost:8081/api/bank/balance")
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .body(String.class);

        return "Fetched for user (" + authorizedClient.getPrincipalName() + "): " + response;
    }

    @GetMapping("admin-reports")
    public String getAdminReports(
            @RegisteredOAuth2AuthorizedClient("banking-user")
            OAuth2AuthorizedClient authorizedClient) {

        String accessToken = authorizedClient.getAccessToken().getTokenValue();

        String response = RestClient.create()
                .get()
                .uri("http://localhost:8081/api/bank/admin/reports")
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .body(String.class);

        return "Admin report for (" + authorizedClient.getPrincipalName() + "): " + response;
    }
}
