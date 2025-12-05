package fr.koumare.tp1_ynov.domain.usercase.customer;

import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetCustomer {

    private final CustomerRepository repo;

    public Customer get(Customer.Id id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + id.value()));
    }
}
