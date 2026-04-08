package se.edugrade.java25.enterprise.gym.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.edugrade.java25.enterprise.gym.dto.BookingRequest;
import se.edugrade.java25.enterprise.gym.dto.BookingResponse;
import se.edugrade.java25.enterprise.gym.dto.GymClassRequest;
import se.edugrade.java25.enterprise.gym.dto.GymClassResponse;
import se.edugrade.java25.enterprise.gym.service.BookingService;
import se.edugrade.java25.enterprise.gym.service.GymClassService;

import java.util.List;

@RestController
@RequestMapping("/classes")
public class GymClassController {

    private final GymClassService gymClassService;
    private final BookingService bookingService;

    public GymClassController(GymClassService gymClassService, BookingService bookingService) {
        this.gymClassService = gymClassService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<Page<GymClassResponse>> getAllGymClasses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name,asc") String[] sort
    ) {
        Sort sorting = Sort.by(Sort.Order.asc("name"));
        Pageable pageable = PageRequest.of(page, size, sorting);
        Page<GymClassResponse> result = gymClassService.getAllGymClasses(pageable);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GymClassResponse> getGymClassById(@PathVariable Long id){
        GymClassResponse response = gymClassService.getGymClassById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<GymClassResponse>> getClassesByInstructor(
            @RequestParam String instructor) {
        List<GymClassResponse> classes = gymClassService.getClassesByInstructor(instructor);
        return ResponseEntity.ok(classes);
    }

    @PostMapping
    public ResponseEntity<GymClassResponse> createGymClass(
            @Valid @RequestBody GymClassRequest request) {
        GymClassResponse response = gymClassService.createGymClass(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GymClassResponse> updateGymClass(
            @PathVariable Long id,
            @Valid @RequestBody GymClassRequest request) {
        GymClassResponse response = gymClassService.updateGymClass(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGymClass(@PathVariable Long id) {
        gymClassService.deleteGymClass(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/bookings")
    public ResponseEntity<BookingResponse> createBooking(
            @PathVariable Long id,
            @Valid @RequestBody BookingRequest request) {
        BookingResponse booking = bookingService.createBooking(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }


}
