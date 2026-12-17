package com.society.community.amenity;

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

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class AmenityControllerIntegrationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void createAmenityAndRetrieveIt() throws Exception {
		String request = """
				{
				  "name": "Community Gym Integration",
				  "description": "Fitness room",
				  "location": "Ground floor",
				  "openingTime": "06:00:00",
				  "closingTime": "22:00:00",
				  "capacity": 20,
				  "bookingRequired": true,
				  "active": true
				}
				""";

		mockMvc.perform(post("/amenities")
						.contentType(MediaType.APPLICATION_JSON)
						.content(request))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.name").value("Community Gym Integration"))
				.andExpect(jsonPath("$.data.openingTime").value("06:00:00"))
				.andExpect(jsonPath("$.data.bookingRequired").value(true));

		mockMvc.perform(get("/amenities"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].name").value("Community Gym Integration"));
	}

	@Test
	void rejectsInvalidOperatingHours() throws Exception {
		String request = """
				{
				  "name": "Invalid Hours Amenity",
				  "location": "Ground floor",
				  "openingTime": "22:00:00",
				  "closingTime": "06:00:00",
				  "capacity": 10,
				  "bookingRequired": false,
				  "active": true
				}
				""";

		mockMvc.perform(post("/amenities")
						.contentType(MediaType.APPLICATION_JSON)
						.content(request))
				.andExpect(status().isBadRequest());
	}
}
