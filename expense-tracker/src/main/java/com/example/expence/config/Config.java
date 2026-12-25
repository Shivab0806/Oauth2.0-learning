package com.example.expence.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.web.client.RestClient;

@Configuration
public class Config {

    @Bean
    public RestClient bankingRestClient(
            OAuth2AuthorizedClientManager authorizedClientManager) {

        return RestClient.builder()
                .requestInterceptor((request, body, execution) -> {

                    OAuth2AuthorizeRequest authorizeRequest =
                            OAuth2AuthorizeRequest
                                    .withClientRegistrationId("banking")
                                    .principal("expense-tracker")
                                    .build();

                    OAuth2AuthorizedClient authorizedClient =
                            authorizedClientManager.authorize(authorizeRequest);

                    if (authorizedClient == null) {
                        throw new IllegalStateException(
                                "Unable to obtain OAuth2 access token"
                        );
                    }

                    String accessToken = authorizedClient
                            .getAccessToken()
                            .getTokenValue();

                    request.getHeaders().setBearerAuth(accessToken);

                    return execution.execute(request, body);
                })
                .build();
    }
}
