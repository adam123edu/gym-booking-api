package se.edugrade.java25.enterprise.gym.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import se.edugrade.java25.enterprise.gym.dto.BookingResponse;
import se.edugrade.java25.enterprise.gym.dto.GymClassResponse;
import se.edugrade.java25.enterprise.gym.exception.GymClassNotFoundException;
import se.edugrade.java25.enterprise.gym.security.JwtAuthenticationFilter;
import se.edugrade.java25.enterprise.gym.security.JwtUtil;
import se.edugrade.java25.enterprise.gym.security.SecurityConfig;
import se.edugrade.java25.enterprise.gym.service.BookingService;
import se.edugrade.java25.enterprise.gym.service.GymClassService;

import java.util.List;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;

@WebMvcTest(GymClassController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class})
class GymControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    private GymClassService gymClassService;

    @MockitoBean
    private BookingService bookingService;

    @MockitoBean
    private JwtUtil jwtUtil;

    private final GymClassResponse sampleResponse = new GymClassResponse(
            1L,
            "Yoga",
            "Viktor Shynul",
            "Morning yoga for all levels",
            "Monday",
            "09:00",
            60,
            15,
            List.of()
    );

    @Test
    @DisplayName("GET /classes should return 200 without authentication")
    void getAll_noAuth_returns200() throws Exception {

        when(gymClassService.getAllGymClasses(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(sampleResponse)));

        mockMvc.perform(get("/classes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Yoga"))
                .andExpect(jsonPath("$.content[0].instructor").value("Viktor Shynul"));
    }

    @Test
    @DisplayName("GET /classes{id} should return 200 without authentication")
    void getBy_noAuth_returns200() throws Exception {

        when(gymClassService.getGymClassById(1L))
                .thenReturn(sampleResponse);

        mockMvc.perform(get("/classes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Yoga"))
                .andExpect(jsonPath("$.instructor").value("Viktor Shynul"));
    }

    @Test
    @DisplayName("POST /classes with ADMIN should return 201")
    void create_withAdmin_returns201() throws Exception {

        when(gymClassService.createGymClass(any()))
                .thenReturn(sampleResponse);

        String requestBody = """
                {
                    "name": "Yoga",
                    "instructor": "Viktor Shynul",
                    "description": "Morning yoga for all levels",
                    "dayOfWeek": "Monday",
                    "startTime": "09:00",
                    "durationMinutes": 60,
                    "maxParticipants": 15
                }
                """;

        mockMvc.perform(post("/classes")
                .with(user("admin").roles("ADMIN"))
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Yoga"));
    }

    @Test
    @DisplayName("POST /classes without authentication should return 401")
    void create_noAuth_returns401() throws Exception {

        String body = """
            {
                "name": "Pilates",
                "instructor": "Liridon Nuha",
                "description": "Evening Pilates session",
                "dayOfTheWeek": "Friday",
                "startTime": "19:00",
                "durationMinutes": 50,
                "maxParticipants": 12
            }
            """;

        mockMvc.perform(post("/classes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isUnauthorized());

    }

    @Test
    @DisplayName("POST /classes with USER should return 403")
    void create_withUser_returns403() throws Exception {

        String newClassJs = """
            {
                "name": "Pilates",
                "instructor": "Liridon Nuha",
                "description": "Evening Pilates session",
                "dayOfTheWeek": "Friday",
                "startTime": "19:00",
                "durationMinutes": 50,
                "maxParticipants": 12
            }
            """;

        mockMvc.perform(post("/classes")
                .with(user("user").roles("USER"))
                .contentType(MediaType.APPLICATION_JSON)
                .content(newClassJs))
                .andExpect(status().isForbidden());

    }

    @Test
    @DisplayName("POST /classes/{id} bookings with user should return 201")
    void createBooking_withUser_returns201() throws Exception {

        String bookingJson = """
            {
                "participantName": "Muhammad Ali",
                "email": "ali@example.com"
            }
            """;

        BookingResponse sampleBooking = new BookingResponse(
                1L,
                "Muhammad Ali",
                "ali@example.com",
                1L
        );
        when(bookingService.createBooking(eq(1L), any())).thenReturn(sampleBooking);

        mockMvc.perform(post("/classes/1/bookings")
                .with(user("user").roles("USER"))
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookingJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.participantName").value("Muhammad Ali"))
                .andExpect(jsonPath("$.email").value("ali@example.com"));
    }

    @Test
    @DisplayName("POST /classes with invalid body should return 400")
    void create_withInvalidBody_returns400() throws Exception {

        String invalidBody = """
            {
                "instructor": "Viktor Shynul",
                "description": "Morning yoga for all levels",
                "dayOfWeek": "Monday",
                "startTime": "09:00",
                "durationMinutes": 60,
                "maxParticipants": 15
            }
            """;

        mockMvc.perform(post("/classes")
                .with(user("admin").roles("ADMIN"))
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidBody))
                .andExpect(status().isBadRequest());

    }

    @Test
    @DisplayName("GET /classes{id} that doesnt exist should return 404")
    void getById_notFound_returns404() throws Exception {

        when(gymClassService.getGymClassById(999L))
                .thenThrow(new GymClassNotFoundException(999L));

        mockMvc.perform(get("/classes/999"))
                .andExpect(status().isNotFound());
    }
}