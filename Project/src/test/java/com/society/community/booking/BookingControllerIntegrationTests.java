package com.society.community.booking;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.society.community.amenity.entity.Amenity;
import com.society.community.amenity.repository.AmenityRepository;
import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import java.time.LocalTime;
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
class BookingControllerIntegrationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private AmenityRepository amenityRepository;

	@Autowired
	private FlatRepository flatRepository;

	@Autowired
	private ResidentRepository residentRepository;

	private Amenity amenity;
	private Resident resident;

	@BeforeEach
	void setUp() {
		amenity = amenityRepository.saveAndFlush(new Amenity(
				"Booking Amenity",
				"Integration test amenity",
				"Ground floor",
				LocalTime.of(6, 0),
				LocalTime.of(22, 0),
				10,
				true,
				true));
		Flat flat = flatRepository.saveAndFlush(new Flat("BK-101"));
		resident = residentRepository.saveAndFlush(
				new Resident("Booking Test Resident", "booking-test@example.com", null, flat));
	}

	@Test
	void createsAndRetrievesBooking() throws Exception {
		mockMvc.perform(post("/bookings")
						.contentType(MediaType.APPLICATION_JSON)
						.content(bookingRequest("10:00:00", "11:00:00", "PENDING")))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.status").value("PENDING"))
				.andExpect(jsonPath("$.data.amenityName").value("Booking Amenity"))
				.andExpect(jsonPath("$.data.residentName").value("Booking Test Resident"));

		mockMvc.perform(get("/bookings"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].amenityName").value("Booking Amenity"));
	}

	@Test
	void rejectsOverlappingBooking() throws Exception {
		mockMvc.perform(post("/bookings")
						.contentType(MediaType.APPLICATION_JSON)
						.content(bookingRequest("10:00:00", "11:00:00", "PENDING")))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/bookings")
						.contentType(MediaType.APPLICATION_JSON)
						.content(bookingRequest("10:30:00", "11:30:00", "CONFIRMED")))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value(
						"The amenity already has a booking during that time."));
	}

	@Test
	void rejectsBookingOutsideOperatingHours() throws Exception {
		mockMvc.perform(post("/bookings")
						.contentType(MediaType.APPLICATION_JSON)
						.content(bookingRequest("05:00:00", "06:00:00", "PENDING")))
				.andExpect(status().isConflict());
	}

	private String bookingRequest(String startTime, String endTime, String status) {
		return """
				{
				  "residentId": %d,
				  "amenityId": %d,
				  "bookingDate": "2027-01-15",
				  "startTime": "%s",
				  "endTime": "%s",
				  "status": "%s",
				  "remarks": "Integration test booking"
				}
				""".formatted(resident.getId(), amenity.getId(), startTime, endTime, status);
	}
}
