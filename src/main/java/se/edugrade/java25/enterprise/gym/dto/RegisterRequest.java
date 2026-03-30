package se.edugrade.java25.enterprise.gym.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(

        @NotBlank String username,
        @NotBlank String password
) {
}
