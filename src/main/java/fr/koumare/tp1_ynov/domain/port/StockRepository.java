package fr.koumare.tp1_ynov.domain.port;

import fr.koumare.tp1_ynov.domain.model.Stock;

import java.util.List;

public interface StockRepository {

        List<Stock> findAll();
        Stock save(Stock stock);

}
