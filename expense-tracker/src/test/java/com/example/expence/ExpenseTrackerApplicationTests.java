package com.example.expence;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"EXPENSE_CLIENT_SECRET=test-expense-secret",
		"EXPENSE_USER_CLIENT_SECRET=test-user-secret"
})
class ExpenseTrackerApplicationTests {

	@Test
	void contextLoads() {
	}

}
