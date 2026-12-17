package com.society.community.notice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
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
class NoticeControllerIntegrationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void performsNoticeCrud() throws Exception {
		String response = mockMvc.perform(post("/notices")
						.contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Annual meeting", LocalDate.now(), null, true)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.data.title").value("Annual meeting"))
				.andExpect(jsonPath("$.data.noticeType").value("MEETING"))
				.andReturn()
				.getResponse()
				.getContentAsString();
		Long noticeId = com.fasterxml.jackson.databind.json.JsonMapper.builder().build()
				.readTree(response).path("data").path("id").asLong();

		mockMvc.perform(get("/notices/{id}", noticeId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.id").value(noticeId));

		mockMvc.perform(get("/notices"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].title").value("Annual meeting"));

		mockMvc.perform(put("/notices/{id}", noticeId)
						.contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Annual residents meeting", LocalDate.now(), null, true)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.title").value("Annual residents meeting"));

		mockMvc.perform(delete("/notices/{id}", noticeId))
				.andExpect(status().isOk());

		mockMvc.perform(get("/notices/{id}", noticeId))
				.andExpect(status().isNotFound());
	}

	@Test
	void rejectsDuplicateActiveNoticeButAllowsInactiveDuplicate() throws Exception {
		LocalDate publishDate = LocalDate.now();
		String activeRequest = noticeRequest("Pool closure", publishDate, null, true);

		mockMvc.perform(post("/notices").contentType(MediaType.APPLICATION_JSON).content(activeRequest))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/notices").contentType(MediaType.APPLICATION_JSON).content(activeRequest))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value(
						"An active notice with the same title and publish date already exists."));

		mockMvc.perform(post("/notices")
						.contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Pool closure", publishDate, null, false)))
				.andExpect(status().isCreated());
	}

	@Test
	void activeNoticesExcludeInactiveExpiredAndNotYetPublishedItems() throws Exception {
		LocalDate today = LocalDate.now();
		mockMvc.perform(post("/notices").contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Current notice", today, today.plusDays(1), true)))
				.andExpect(status().isCreated());
		mockMvc.perform(post("/notices").contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Expired notice", today.minusDays(2), today.minusDays(1), true)))
				.andExpect(status().isCreated());
		mockMvc.perform(post("/notices").contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Inactive notice", today, null, false)))
				.andExpect(status().isCreated());
		mockMvc.perform(post("/notices").contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Future notice", today.plusDays(1), null, true)))
				.andExpect(status().isCreated());

		mockMvc.perform(get("/notices/active"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.length()").value(1))
				.andExpect(jsonPath("$.data[0].title").value("Current notice"));
	}

	@Test
	void rejectsExpiryDateBeforePublishDate() throws Exception {
		mockMvc.perform(post("/notices")
						.contentType(MediaType.APPLICATION_JSON)
						.content(noticeRequest("Invalid date range",
								LocalDate.now(), LocalDate.now().minusDays(1), true)))
				.andExpect(status().isBadRequest());
	}

	private String noticeRequest(String title, LocalDate publishDate, LocalDate expiryDate, boolean active) {
		String expiryValue = expiryDate == null ? "null" : "\"" + expiryDate + "\"";
		return """
				{
				  "title": "%s",
				  "description": "Notice details for integration testing.",
				  "noticeType": "MEETING",
				  "publishDate": "%s",
				  "expiryDate": %s,
				  "active": %s
				}
				""".formatted(title, publishDate, expiryValue, active);
	}
}
