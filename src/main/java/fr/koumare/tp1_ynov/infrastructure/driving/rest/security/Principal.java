package fr.koumare.tp1_ynov.infrastructure.driving.rest.security;

/**
 * Représente l'utilisateur connecté.
 * login = login de l'utilisateur
 * customerId = id du client bancaire associé
 */
public record Principal(String login, String customerId) {
}
