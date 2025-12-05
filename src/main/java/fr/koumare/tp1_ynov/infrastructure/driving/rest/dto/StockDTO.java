package fr.koumare.tp1_ynov.infrastructure.driving.rest.dto;

import fr.koumare.tp1_ynov.domain.model.Stock;

public record StockDTO(String symbol, String name, double price) {
    public static StockDTO fromDomain(Stock s) {
        return new StockDTO(s.symbol().value(), s.name().value(), s.price().value());
    }
}

