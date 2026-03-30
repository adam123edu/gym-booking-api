package se.edugrade.java25.enterprise.gym.dto;

public record AuthResponse(

        String accessToken,
        String tokenType,
        long expiresIn


) {
}
