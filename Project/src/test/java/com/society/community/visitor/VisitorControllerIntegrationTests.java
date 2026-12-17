package com.society.community.visitor;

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
class VisitorControllerIntegrationTests {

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
		flat = flatRepository.saveAndFlush(new Flat("VIS-101"));
		resident = residentRepository.saveAndFlush(
				new Resident("Visitor Test Resident", "visitor-test@example.com", null, flat));
	}

	@Test
	void createsAndRetrievesVisitor() throws Exception {
		mockMvc.perform(post("/visitors")
						.contentType(MediaType.APPLICATION_JSON)
						.content(visitorRequest("EXPECTED", null, null)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.visitorName").value("Test Visitor"))
				.andExpect(jsonPath("$.data.status").value("EXPECTED"))
				.andExpect(jsonPath("$.data.flatNumber").value("VIS-101"));

		mockMvc.perform(get("/visitors"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].residentName").value("Visitor Test Resident"));
	}

	@Test
	void rejectsInvalidPhoneNumber() throws Exception {
		String invalidRequest = visitorRequest("EXPECTED", null, null)
				.replace("+919876543210", "not-a-phone");

		mockMvc.perform(post("/visitors")
						.contentType(MediaType.APPLICATION_JSON)
						.content(invalidRequest))
				.andExpect(status().isBadRequest());
	}

	@Test
	void rejectsCheckoutBeforeCheckin() throws Exception {
		String invalidRequest = visitorRequest("CHECKED_OUT", "12:00:00", "11:00:00");

		mockMvc.perform(post("/visitors")
						.contentType(MediaType.APPLICATION_JSON)
						.content(invalidRequest))
				.andExpect(status().isBadRequest());
	}

	@Test
	void checkedOutVisitorCannotCheckInAgain() throws Exception {
		String response = mockMvc.perform(post("/visitors")
						.contentType(MediaType.APPLICATION_JSON)
						.content(visitorRequest("CHECKED_OUT", "10:00:00", "11:00:00")))
				.andExpect(status().isCreated())
				.andReturn()
				.getResponse()
				.getContentAsString();
		Long visitorId = com.fasterxml.jackson.databind.json.JsonMapper.builder().build()
				.readTree(response).path("data").path("id").asLong();

		mockMvc.perform(put("/visitors/{id}", visitorId)
						.contentType(MediaType.APPLICATION_JSON)
						.content(visitorRequest("CHECKED_IN", "10:00:00", null)))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value(
						"A checked-out visitor cannot be checked in again."));
	}

	@Test
	void returnsNotFoundWhenResidentDoesNotExist() throws Exception {
		String request = visitorRequest("EXPECTED", null, null)
				.replace("\"residentId\": " + resident.getId(), "\"residentId\": 999999");

		mockMvc.perform(post("/visitors")
						.contentType(MediaType.APPLICATION_JSON)
						.content(request))
				.andExpect(status().isNotFound());
	}

	private String visitorRequest(String status, String checkInTime, String checkOutTime) {
		return """
				{
				  "visitorName": "Test Visitor",
				  "phoneNumber": "+919876543210",
				  "purpose": "Family visit",
				  "residentId": %d,
				  "flatId": %d,
				  "visitDate": "%s",
				  "checkInTime": %s,
				  "checkOutTime": %s,
				  "status": "%s",
				  "remarks": "Integration test"
				}
				""".formatted(
				resident.getId(),
				flat.getId(),
				LocalDate.of(2027, 1, 15),
				jsonValue(checkInTime),
				jsonValue(checkOutTime),
				status);
	}

	private String jsonValue(String value) {
		return value == null ? "null" : "\"" + value + "\"";
	}
}
