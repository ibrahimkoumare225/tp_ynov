package fr.koumare.tp1_ynov.infrastructure.driving.web;

import com.github.f4b6a3.ulid.Ulid;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.usercase.account.CreateAccount;
import fr.koumare.tp1_ynov.domain.usercase.account.ListAccounts;
import fr.koumare.tp1_ynov.domain.usercase.customer.GetCustomer;
import fr.koumare.tp1_ynov.domain.usercase.customer.ListCustomer;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.AccountDTO;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.CustomerDTO;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.security.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class PageController {

    private final ListAccounts listAccounts;
    private final CreateAccount createAccount;
    private final GetCustomer getCustomer;
    private final ListCustomer listCustomer;  // <-- AJOUT NÉCESSAIRE

    /* --------------------------------------------
     * EXTRAIRE customerId DU JWT
     * -------------------------------------------- */
    private String extractCustomerIdFromToken() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        Object principal = auth.getPrincipal();
        if (principal instanceof Principal p) {
            return p.customerId();
        }

        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }

    /* --------------------------------------------
     * PAGES HTML
     * -------------------------------------------- */

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/list-customer")
    public String listCustomerPage(Model model) {
        List<CustomerDTO> customers = listCustomer.all()
                .stream()
                .map(CustomerDTO::fromDomain)
                .toList();
        model.addAttribute("customers", customers);
        return "customers/index";
    }

    @GetMapping("/customers/{customerId}/accounts")
    public String customerAccountsPage(@PathVariable String customerId, Model model) {
        model.addAttribute("customerId", customerId);
        return "accounts/detail";
    }

    /* --------------------------------------------
     * API PROTÉGÉE PAR JWT
     * -------------------------------------------- */

    @GetMapping("/api/customers/{customerId}")
    @ResponseBody
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable String customerId) {

        if (!extractCustomerIdFromToken().equals(customerId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        Customer.Id cid = new Customer.Id(Ulid.from(customerId));
        var customer = getCustomer.get(cid);

        return ResponseEntity.ok(CustomerDTO.fromDomain(customer));
    }

    @GetMapping("/api/customers/{customerId}/accounts")
    @ResponseBody
    public ResponseEntity<List<AccountDTO>> getAccountsByCustomer(@PathVariable String customerId) {

        if (!extractCustomerIdFromToken().equals(customerId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        List<AccountDTO> accounts = listAccounts
                .forClient(new Customer.Id(Ulid.from(customerId)))
                .stream()
                .map(AccountDTO::fromDomain)
                .toList();

        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/stocks")
    public String stocksPage() {
        return "stocks/stocks";
    }

}
