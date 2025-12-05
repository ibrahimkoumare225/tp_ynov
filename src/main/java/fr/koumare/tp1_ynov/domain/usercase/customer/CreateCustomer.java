package fr.koumare.tp1_ynov.domain.usercase.customer;


import com.github.f4b6a3.ulid.Ulid;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@RequiredArgsConstructor
@Slf4j
public class CreateCustomer {
    private final CustomerRepository customerRepository;


    public Customer create(Name lastName, Name firstName) {
        if (customerRepository.existsBy(lastName, firstName)) {
            throw new ClientAlreadyExistsException(lastName, firstName);
        }
        Customer client = new Customer(new Customer.Id(Ulid.fast()), lastName, firstName);
        Customer saved = customerRepository.add(client);
        log.debug("Created client {} {} with id {}", saved.firstName(), saved.lastName(), saved.id());
        return saved;
    }

    public static class ClientAlreadyExistsException extends RuntimeException {
        public ClientAlreadyExistsException(Name lastName, Name firstName) {
            super("Client already exists: " + lastName.value() + " " + firstName.value());
        }
    }
}
