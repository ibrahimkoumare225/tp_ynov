package fr.koumare.tp1_ynov.domain.model;

public record Stock(
        Id id,
        Symbol symbol,
        Name name,
        Price price
) {
    public record Id(String value) {}
    public record Symbol(String value) {}
    public record Name(String value) {}
    public record Price(double value) {}
}

