package fr.koumare.tp1_ynov.infrastructure.driven.jpa;

import fr.koumare.tp1_ynov.infrastructure.driven.jpa.entity.StockEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaStockSpringRepository extends JpaRepository<StockEntity, String> {


}