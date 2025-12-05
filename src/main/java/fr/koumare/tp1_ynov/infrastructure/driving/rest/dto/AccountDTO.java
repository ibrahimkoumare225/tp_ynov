package fr.koumare.tp1_ynov.infrastructure.driving.rest.dto;

import fr.koumare.tp1_ynov.domain.model.Account;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Requête de création d'un compte")
public record AccountDTO(
        String id,
        String name,
        String type,
        double amount

) {


    public static AccountDTO fromDomain(Account account) {
        return new AccountDTO(
                account.id().value().toString(),
                account.name().value(),
                account.type().name(),
                account.amount().value()
        );
    }
}
