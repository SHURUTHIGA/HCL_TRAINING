package com.society.community.billing;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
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
class BillControllerIntegrationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private FlatRepository flatRepository;

	@Autowired
	private ResidentRepository residentRepository;

	private Flat flat;
	private Resident resident;

	@BeforeEach
	void setUp() {
		flat = flatRepository.saveAndFlush(new Flat("BILL-101"));
		resident = residentRepository.saveAndFlush(
				new Resident("Billing Test Resident", "billing-test@example.com", null, flat));
	}

	@Test
	void performsBillCrudAndFiltersByResidentFlatAndPendingStatus() throws Exception {
		String response = mockMvc.perform(post("/billing")
						.contentType(MediaType.APPLICATION_JSON)
						.content(billRequest("MAINTENANCE", "PENDING", null, null, 12)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.billNumber").isNotEmpty())
				.andExpect(jsonPath("$.data.billNumber").value(org.hamcrest.Matchers.startsWith("BILL-")))
				.andExpect(jsonPath("$.data.residentName").value("Billing Test Resident"))
				.andExpect(jsonPath("$.data.flatNumber").value("BILL-101"))
				.andReturn()
				.getResponse()
				.getContentAsString();
		Long billId = com.fasterxml.jackson.databind.json.JsonMapper.builder().build()
				.readTree(response).path("data").path("id").asLong();

		mockMvc.perform(get("/billing"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.length()").value(1));
		mockMvc.perform(get("/billing/{id}", billId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.id").value(billId));
		mockMvc.perform(get("/billing/resident/{residentId}", resident.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.length()").value(1));
		mockMvc.perform(get("/billing/flat/{flatId}", flat.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.length()").value(1));
		mockMvc.perform(get("/billing/pending"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].paymentStatus").value("PENDING"));

		mockMvc.perform(put("/billing/{id}", billId)
						.contentType(MediaType.APPLICATION_JSON)
						.content(billRequest("MAINTENANCE", "PAID",
								LocalDate.now().toString(), "BANK_TRANSFER", 12)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.paymentStatus").value("PAID"))
				.andExpect(jsonPath("$.data.paymentDate").value(LocalDate.now().toString()));
		mockMvc.perform(get("/billing/pending"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.length()").value(0));

		mockMvc.perform(delete("/billing/{id}", billId))
				.andExpect(status().isOk());
		mockMvc.perform(get("/billing/{id}", billId))
				.andExpect(status().isNotFound());
	}

	@Test
	void preventsDuplicateBillsForSameFlatAndBillingPeriod() throws Exception {
		String request = billRequest("WATER", "PENDING", null, null, 11);

		mockMvc.perform(post("/billing").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isCreated());
		mockMvc.perform(post("/billing").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value(
						"A bill already exists for this flat, bill type, and billing period."));
	}

	@Test
	void requiresPaymentDateOnlyForPaidBills() throws Exception {
		mockMvc.perform(post("/billing")
						.contentType(MediaType.APPLICATION_JSON)
						.content(billRequest("PARKING", "PAID", null, "CASH", 10)))
				.andExpect(status().isBadRequest());

		mockMvc.perform(post("/billing")
						.contentType(MediaType.APPLICATION_JSON)
						.content(billRequest("PARKING", "PENDING", LocalDate.now().toString(), null, 10)))
				.andExpect(status().isBadRequest());
	}

	@Test
	void rejectsPaymentDateBeforeBillCreation() throws Exception {
		String response = mockMvc.perform(post("/billing")
						.contentType(MediaType.APPLICATION_JSON)
						.content(billRequest("ELECTRICITY", "PENDING", null, null, 9)))
				.andExpect(status().isCreated())
				.andReturn()
				.getResponse()
				.getContentAsString();
		Long billId = com.fasterxml.jackson.databind.json.JsonMapper.builder().build()
				.readTree(response).path("data").path("id").asLong();

		mockMvc.perform(put("/billing/{id}", billId)
						.contentType(MediaType.APPLICATION_JSON)
						.content(billRequest("ELECTRICITY", "PAID",
								LocalDate.now().minusDays(1).toString(), "CASH", 9)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value(
						"paymentDate cannot be before the bill creation date."));
	}

	@Test
	void rejectsMissingResidentAndInvalidAmount() throws Exception {
		String missingResident = billRequest("OTHER", "PENDING", null, null, 8)
				.replace("\"residentId\": " + resident.getId(), "\"residentId\": 999999");
		mockMvc.perform(post("/billing").contentType(MediaType.APPLICATION_JSON).content(missingResident))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("Resident not found with id: 999999"));

		String invalidAmount = billRequest("OTHER", "PENDING", null, null, 7)
				.replace("\"amount\": 1250.00", "\"amount\": 0");
		mockMvc.perform(post("/billing").contentType(MediaType.APPLICATION_JSON).content(invalidAmount))
				.andExpect(status().isBadRequest());
	}

	private String billRequest(String billType, String paymentStatus,
			String paymentDate, String paymentMethod, int billingMonth) {
		return """
				{
				  "residentId": %d,
				  "flatId": %d,
				  "billType": "%s",
				  "billingMonth": %d,
				  "billingYear": 2026,
				  "amount": 1250.00,
				  "dueDate": "2026-12-31",
				  "paymentDate": %s,
				  "paymentStatus": "%s",
				  "paymentMethod": %s,
				  "remarks": "Integration test bill"
				}
				""".formatted(
				resident.getId(),
				flat.getId(),
				billType,
				billingMonth,
				paymentDate == null ? "null" : "\"" + paymentDate + "\"",
				paymentStatus,
				paymentMethod == null ? "null" : "\"" + paymentMethod + "\"");
	}
}
