package fr.koumare.tp1_ynov.infrastructure.driven.jpa;

import fr.koumare.tp1_ynov.domain.model.Stock;
import fr.koumare.tp1_ynov.domain.port.StockRepository;
import fr.koumare.tp1_ynov.infrastructure.driven.jpa.entity.StockEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaStockRepository implements StockRepository {

    private final JpaStockSpringRepository springRepository;

    private StockEntity toEntity(Stock stock) {
        StockEntity entity = new StockEntity();
        entity.setId(stock.id().value());
        entity.setSymbol(stock.symbol().value());
        entity.setName(stock.name().value());
        entity.setPrice(stock.price().value());
        return entity;
    }

    private Stock toDomain(StockEntity e) {
        return new Stock(
                new Stock.Id(e.getId()),
                new Stock.Symbol(e.getSymbol()),
                new Stock.Name(e.getName()),
                new Stock.Price(e.getPrice())
        );
    }

    @Override
    public List<Stock> findAll() {
        return springRepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Stock save(Stock stock) {
        StockEntity saved = springRepository.save(toEntity(stock));
        return toDomain(saved);
    }
}
