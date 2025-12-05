package fr.koumare.tp1_ynov.infrastructure.driving.rest.dto;

public record AuthResponse(
        String token,
        String login,
        String customerId
) {
}
