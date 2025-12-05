package fr.koumare.tp1_ynov.domain.port;

import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface CustomerRepository {

    List<Customer> findAll();

    Customer add(Customer client);

    boolean existsBy(Name lastName, Name firstName);

    boolean existsById(Customer.Id clientId);

    Optional<Customer> findById(Customer.Id id);

}