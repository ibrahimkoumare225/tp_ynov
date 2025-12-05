package fr.koumare.tp1_ynov.infrastructure.driving.rest;

import com.github.f4b6a3.ulid.Ulid;
import fr.koumare.tp1_ynov.domain.model.Account;
import fr.koumare.tp1_ynov.domain.model.Amount;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.enums.TypeAccounts;
import fr.koumare.tp1_ynov.domain.usercase.account.CreateAccount;
import fr.koumare.tp1_ynov.domain.usercase.account.ListAccounts;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.AccountDTO;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.CreateAccountRequest;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.security.Principal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Slf4j
@RequiredArgsConstructor
@RestController
@Tag(name = "Comptes", description = "Gestion des comptes")
@RequestMapping("/api/accounts")
public class AccountControllerRest {

    private final ListAccounts listAccounts;
    private final CreateAccount createAccount;

    @GetMapping
    @Operation(summary = "Liste les comptes du client connecté")
    @ApiResponse(responseCode = "200", description = "Liste des comptes")
    public List<AccountDTO> list() {
        Customer.Id clientId = extractClientId();
        log.info("Appel GET /api/accounts pour {}", clientId);
        var accounts = listAccounts.forClient(clientId);
        return accounts.stream().map(AccountDTO::fromDomain).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un compte")
    @ApiResponse(responseCode = "201", description = "Compte créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public AccountDTO create(@RequestBody @Valid CreateAccountRequest request) {
        Customer.Id clientId = extractClientId();
        log.info("Appel POST /api/accounts pour {}", clientId);

        Account saved = createAccount.create(
                clientId,
                new Account.Name(request.name()),
                TypeAccounts.valueOf(request.type()),
                Amount.fromCents(request.amountCents())
        );
        return AccountDTO.fromDomain(saved);
    }

    /**
     * Récupère le clientId depuis le JWT
     */
    private Customer.Id extractClientId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getPrincipal() == null) {
            throw new ResponseStatusException(UNAUTHORIZED, "Not authenticated");
        }

        Object principal = auth.getPrincipal();

        if (principal instanceof Principal p) {
            return new Customer.Id(Ulid.from(p.customerId()));
        }

        throw new ResponseStatusException(UNAUTHORIZED, "Invalid authentication principal");
    }

}
