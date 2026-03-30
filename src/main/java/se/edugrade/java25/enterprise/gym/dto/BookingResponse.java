package se.edugrade.java25.enterprise.gym.dto;

public record BookingResponse(

        Long id,
        String participantName,
        String email,
        Long gymClassId
) {
}
