package fr.koumare.tp1_ynov.domain.usercase.customer;


import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class ListCustomer {
    private final CustomerRepository customerRepository;


    public List<Customer> all() {
        log.debug("Listing all clients");
        return customerRepository.findAll();
    }
}
