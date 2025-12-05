package fr.koumare.tp1_ynov.infrastructure.driving.rest;

import fr.koumare.tp1_ynov.domain.usercase.stock.ListStocks;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.StockDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@Tag(name = "Stock", description = "Manage stocks")
@RequiredArgsConstructor
public class StockController {

    private final ListStocks listStocks;

    @GetMapping
    public List<StockDTO> getAll() {
        return listStocks.list().stream().map(StockDTO::fromDomain).toList();
    }
}

