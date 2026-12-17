package com.society.community.expense;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
@Transactional
class ExpenseControllerIntegrationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void createsAndListsExpense() throws Exception {
		mockMvc.perform(post("/expenses")
						.contentType(MediaType.APPLICATION_JSON)
						.content(expenseRequest("Water pump repair", "1250.00", "2026-12-10")))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.title").value("Water pump repair"))
				.andExpect(jsonPath("$.data.category").value("REPAIRS"))
				.andExpect(jsonPath("$.data.status").value("PENDING"));

		mockMvc.perform(get("/expenses"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].title").value("Water pump repair"));
	}

	@Test
	void rejectsDuplicateExpense() throws Exception {
		String request = expenseRequest("Water pump repair", "1250.00", "2026-12-10");

		mockMvc.perform(post("/expenses").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/expenses").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value(
						"An expense with the same title, amount, and date already exists."));
	}

	@Test
	void rejectsFutureExpenseDate() throws Exception {
		mockMvc.perform(post("/expenses")
						.contentType(MediaType.APPLICATION_JSON)
						.content(expenseRequest("Future expense", "100.00", "2999-01-01")))
				.andExpect(status().isBadRequest());
	}

	@Test
	void rejectsNonPositiveAmount() throws Exception {
		mockMvc.perform(post("/expenses")
						.contentType(MediaType.APPLICATION_JSON)
						.content(expenseRequest("Invalid expense", "0.00", "2026-12-10")))
				.andExpect(status().isBadRequest());
	}

	private String expenseRequest(String title, String amount, String expenseDate) {
		return """
				{
				  "title": "%s",
				  "description": "Integration test expense",
				  "category": "REPAIRS",
				  "amount": %s,
				  "expenseDate": "%s",
				  "paymentMethod": "BANK_TRANSFER",
				  "paidTo": "Test Contractor",
				  "status": "PENDING",
				  "remarks": "Test invoice"
				}
				""".formatted(title, amount, expenseDate);
	}
}
