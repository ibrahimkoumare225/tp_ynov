package fr.koumare.tp1_ynov.infrastructure.driving.rest;

import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import fr.koumare.tp1_ynov.domain.usercase.customer.CreateCustomer;
import fr.koumare.tp1_ynov.domain.usercase.customer.ListCustomer;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.CreateCustomerRequest;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.CustomerDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@Tag(name = "Clients", description = "Manage clients")
@RequestMapping("/api/clients")
public class CustomerControllerRest {
    private final ListCustomer listClients;
    private final CreateCustomer createClient;



    @GetMapping("/listes_customers")
    @Operation(summary = "Liste tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients")
    public List<CustomerDTO> getAllClients() {
        return listClients.all().stream().map(CustomerDTO::fromDomain).toList();
    }

    @PostMapping
    @Operation( summary = "Créer un client")
    @ApiResponse(responseCode = "200", description = "Client crée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "409", description = "Client existe déja")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerDTO create(@RequestBody @Valid CreateCustomerRequest dto) {
        var saved = createClient.create(new Name(dto.lastName()), new Name(dto.firstName()));
        return CustomerDTO.fromDomain(saved);
    }
}
