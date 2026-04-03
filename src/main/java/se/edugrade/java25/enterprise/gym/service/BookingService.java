package se.edugrade.java25.enterprise.gym.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.edugrade.java25.enterprise.gym.dto.BookingRequest;
import se.edugrade.java25.enterprise.gym.dto.BookingResponse;
import se.edugrade.java25.enterprise.gym.exception.BookingNotFoundException;
import se.edugrade.java25.enterprise.gym.exception.CapacityExceededException;
import se.edugrade.java25.enterprise.gym.exception.GymClassNotFoundException;
import se.edugrade.java25.enterprise.gym.model.Booking;
import se.edugrade.java25.enterprise.gym.model.GymClass;
import se.edugrade.java25.enterprise.gym.repository.BookingRepository;
import se.edugrade.java25.enterprise.gym.repository.GymClassRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final GymClassRepository gymClassRepository;

    @Transactional
    public BookingResponse createBooking(Long gymClassId, BookingRequest request) {
        GymClass gymClass = gymClassRepository.findById(gymClassId)
                .orElseThrow(() -> new GymClassNotFoundException(gymClassId));

        int currentBookings = gymClass.getBookings() == null ? 0 : gymClass.getBookings().size();
        if (currentBookings >= gymClass.getMaxParticipants()) {
            throw new CapacityExceededException(gymClass.getName(), gymClass.getMaxParticipants());
        }

        Booking booking = new Booking();
        booking.setParticipantName(request.participantName());
        booking.setEmail(request.email());
        booking.setGymClass(gymClass);

        Booking saved = bookingRepository.save(booking);
        return mapToResponse(saved);
    }

    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));
        return mapToResponse(booking);
    }

    public List<BookingResponse> getBookingByGymClass(Long gymClassId) {
        GymClass gymClass = gymClassRepository.findById(gymClassId)
                .orElseThrow(() -> new GymClassNotFoundException(gymClassId));
        return gymClass.getBookings().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    public void deleteBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        bookingRepository.delete(booking);
    }

    private BookingResponse mapToResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getParticipantName(),
                booking.getEmail(),
                booking.getGymClass().getId()
        );
    }

}
