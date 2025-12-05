package fr.koumare.tp1_ynov.domain.usercase.stock;

import fr.koumare.tp1_ynov.domain.model.Stock;
import fr.koumare.tp1_ynov.domain.port.StockRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListStocks {

    private final StockRepository repo;

    public List<Stock> list() {
        return repo.findAll();
    }
}

