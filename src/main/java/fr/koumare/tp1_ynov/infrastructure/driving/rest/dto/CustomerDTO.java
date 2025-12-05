package fr.koumare.tp1_ynov.infrastructure.driving.rest.dto;


import fr.koumare.tp1_ynov.domain.model.Customer;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Requête de création d'un client")
public record CustomerDTO(
        String id,
        @Schema(description = "Prénom du client", example = "Jean")
        @NotBlank(message = "Le prénom est obligatoire")
        String firstName,
        @Schema(description = "Nom du client", example = "Jean")
        @NotBlank(message = "Le Nom est obligatoire")
        String lastName
) {
    public static CustomerDTO fromDomain(Customer customer) {
        return new CustomerDTO(
                customer.id().value().toString(),
                customer.firstName().value(),
                customer.lastName().value()

                );
    }}