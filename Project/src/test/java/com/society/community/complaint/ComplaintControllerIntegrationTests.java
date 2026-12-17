package com.society.community.complaint;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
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
class ComplaintControllerIntegrationTests {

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
		flat = flatRepository.saveAndFlush(new Flat("CMP-101"));
		resident = residentRepository.saveAndFlush(
				new Resident("Complaint Test Resident", "complaint-test@example.com", null, flat));
	}

	@Test
	void createsAndListsComplaint() throws Exception {
		mockMvc.perform(post("/complaints")
						.contentType(MediaType.APPLICATION_JSON)
						.content(complaintRequest("OPEN", "2026-12-14", null)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.title").value("Water leakage"))
				.andExpect(jsonPath("$.data.status").value("OPEN"))
				.andExpect(jsonPath("$.data.residentName").value("Complaint Test Resident"))
				.andExpect(jsonPath("$.data.flatNumber").value("CMP-101"));

		mockMvc.perform(get("/complaints"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].category").value("PLUMBING"));
	}

	@Test
	void rejectsDuplicateActiveComplaint() throws Exception {
		String request = complaintRequest("OPEN", "2026-12-14", null);

		mockMvc.perform(post("/complaints").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/complaints").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value(
						"An active complaint with the same title already exists for this resident and flat."));
	}

	@Test
	void rejectsResolvedDateBeforeCreatedDate() throws Exception {
		mockMvc.perform(post("/complaints")
						.contentType(MediaType.APPLICATION_JSON)
						.content(complaintRequest("OPEN", "2026-12-14", "2026-12-13")))
				.andExpect(status().isBadRequest());
	}

	@Test
	void rejectsComplaintWhenResidentDoesNotExist() throws Exception {
		String request = complaintRequest("OPEN", "2026-12-14", null)
				.replace("\"residentId\": " + resident.getId(), "\"residentId\": 999999");

		mockMvc.perform(post("/complaints").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("Resident not found with id: 999999"));
	}

	@Test
	void closedComplaintCannotBeReopened() throws Exception {
		String response = mockMvc.perform(post("/complaints")
						.contentType(MediaType.APPLICATION_JSON)
						.content(complaintRequest("CLOSED", "2026-12-14", null)))
				.andExpect(status().isCreated())
				.andReturn()
				.getResponse()
				.getContentAsString();
		Long complaintId = com.fasterxml.jackson.databind.json.JsonMapper.builder().build()
				.readTree(response).path("data").path("id").asLong();

		mockMvc.perform(put("/complaints/{id}", complaintId)
						.contentType(MediaType.APPLICATION_JSON)
						.content(complaintRequest("OPEN", "2026-12-14", null)))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value("A closed complaint cannot be reopened."));
	}

	private String complaintRequest(String status, String createdDate, String resolvedDate) {
		return """
				{
				  "title": "Water leakage",
				  "description": "Water is leaking from the bathroom ceiling.",
				  "residentId": %d,
				  "flatId": %d,
				  "category": "PLUMBING",
				  "priority": "HIGH",
				  "status": "%s",
				  "createdDate": "%s",
				  "resolvedDate": %s,
				  "remarks": "Integration test"
				}
				""".formatted(
				resident.getId(),
				flat.getId(),
				status,
				createdDate,
				resolvedDate == null ? "null" : "\"" + resolvedDate + "\"");
	}
}
