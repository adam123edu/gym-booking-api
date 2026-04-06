package se.edugrade.java25.enterprise.gym.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.edugrade.java25.enterprise.gym.dto.BookingRequest;
import se.edugrade.java25.enterprise.gym.dto.BookingResponse;
import se.edugrade.java25.enterprise.gym.dto.GymClassRequest;
import se.edugrade.java25.enterprise.gym.dto.GymClassResponse;
import se.edugrade.java25.enterprise.gym.exception.GymClassNotFoundException;
import se.edugrade.java25.enterprise.gym.model.GymClass;
import se.edugrade.java25.enterprise.gym.repository.GymClassRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GymClassService {

    private final GymClassRepository gymClassRepository;

    @Transactional
    public GymClassResponse createGymClass(GymClassRequest request) {
        GymClass gymClass = new GymClass();
        updateFromRequest(gymClass, request);

        GymClass saved = gymClassRepository.save(gymClass);
        return mapToResponse(saved);

    }

    @Transactional
    public GymClassResponse updateGymClass(Long id, GymClassRequest request) {
        GymClass gymClass = getByIdOrThrow(id);
        updateFromRequest(gymClass, request);

        return mapToResponse(gymClassRepository.save(gymClass));
    }

    @Transactional
    public void deleteGymClass(Long id) {
        getByIdOrThrow(id);
        gymClassRepository.deleteById(id);
    }

    public GymClassResponse getGymClassById(Long id) {
        return mapToResponse(getByIdOrThrow(id));
    }

    public List<GymClassResponse> getClassesByInstructor(String instructor) {
        List<GymClass> classes = gymClassRepository.findByInstructor(instructor);
        return classes.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Page<GymClassResponse> getAllGymClasses(Pageable pageable) {
        return gymClassRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public GymClass getByIdOrThrow(Long id) {
        return gymClassRepository.findById(id)
                .orElseThrow(() -> new GymClassNotFoundException(id));
    }

    private GymClassResponse mapToResponse(GymClass gymClass) {
        List<BookingResponse> bookings = gymClass.getBookings().stream()
                .map(b -> new BookingResponse(
                        b.getId(),
                        b.getParticipantName(),
                        b.getEmail(),
                        b.getGymClass().getId()
                ))
                .toList();

        return new GymClassResponse(
                gymClass.getId(),
                gymClass.getName(),
                gymClass.getInstructor(),
                gymClass.getDescription(),
                gymClass.getDayOfTheWeek(),
                gymClass.getStartTime(),
                gymClass.getDurationMinutes(),
                gymClass.getMaxParticipants(),
                bookings
        );
    }

    private void updateFromRequest(GymClass gymClass, GymClassRequest request) {
        gymClass.setName(request.name());
        gymClass.setInstructor(request.instructor());
        gymClass.setDescription(request.description());
        gymClass.setDayOfTheWeek(request.dayOfWeek());
        gymClass.setStartTime(request.startTime());
        gymClass.setDurationMinutes(request.durationMinutes());
        gymClass.setMaxParticipants(request.maxParticipants());
    }

    public BookingResponse createBooking(Long classId, BookingRequest request) {
        return null;
    }
}