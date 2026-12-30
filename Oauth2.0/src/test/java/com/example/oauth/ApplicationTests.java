package com.example.oauth;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"GOOGLE_OAUTH_CLIENT_ID=test-google-client",
		"GOOGLE_OAUTH_CLIENT_SECRET=test-google-secret",
		"OAUTH2_ADMIN_PASSWORD=test-admin-password",
		"OAUTH2_USER_PASSWORD=test-user-password",
		"EXPENSE_CLIENT_SECRET=test-expense-secret",
		"EXPENSE_USER_CLIENT_SECRET=test-user-secret"
})
class ApplicationTests {

	@Test
	void contextLoads() {
	}

}
