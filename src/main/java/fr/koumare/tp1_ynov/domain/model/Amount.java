package fr.koumare.tp1_ynov.domain.model;

public record Amount(long value) {
    public static Amount fromCents(long cents) {
        return new Amount(cents);
    }
}
