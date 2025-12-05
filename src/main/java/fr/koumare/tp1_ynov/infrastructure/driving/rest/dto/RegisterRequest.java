package fr.koumare.tp1_ynov.infrastructure.driving.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank String login,
        @NotBlank String password,
        @NotBlank String lastName,
        @NotBlank String firstName
) {
}
