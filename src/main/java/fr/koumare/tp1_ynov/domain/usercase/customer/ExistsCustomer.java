package fr.koumare.tp1_ynov.domain.usercase.customer;

import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class ExistsCustomer {
    private final CustomerRepository customerRepository;

    /**
     * Vérifie si un client existe par son nom et prénom
     */
    public boolean existsByName(Name lastName, Name firstName) {
        boolean exists = customerRepository.existsBy(lastName, firstName);
        log.debug("Checking if client exists: {} {} - Result: {}",
                firstName.value(), lastName.value(), exists);
        return exists;
    }

    /**
     * Vérifie si un client existe par son ID
     */
    public boolean existsById(Customer.Id customerId) {
        boolean exists = customerRepository.existsById(customerId);
        log.debug("Checking if client exists with id: {} - Result: {}",
                customerId.value(), exists);
        return exists;
    }

    /**
     * Vérifie si un client existe et lance une exception si non trouvé
     */
    public void ensureExists(Customer.Id clientId) {
        if (!customerRepository.existsById(clientId)) {
            throw new CustomerNotFoundException(clientId);
        }
        log.debug("Client exists with id: {}", clientId.value());
    }

    public static class CustomerNotFoundException extends RuntimeException {
        public CustomerNotFoundException(Customer.Id clientId) {
            super("Customer not found with id: " + clientId.value());
        }
    }
}