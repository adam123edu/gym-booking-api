package se.edugrade.java25.enterprise.gym.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.edugrade.java25.enterprise.gym.dto.BookingRequest;
import se.edugrade.java25.enterprise.gym.dto.BookingResponse;
import se.edugrade.java25.enterprise.gym.service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/classes")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    /**
     * Commented out because booking creation is now handled in GymClassController.
     * originally here but a dummy method was added in GymClassController for test 6.
     * Needed to keep GeneratedRequest tests working while avoiding duplicate endpoints
    @PostMapping("/{id}/bookings")
    public ResponseEntity<BookingResponse> createBooking(
            @PathVariable Long id,
            @Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    */
    @GetMapping("/{id}/bookings")
    public ResponseEntity<List<BookingResponse>> getBookingsByGymClass(@PathVariable Long id) {
        List<BookingResponse> bookings = bookingService.getBookingByGymClass(id);
        return ResponseEntity.ok(bookings);
    }

    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
