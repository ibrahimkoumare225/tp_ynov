package fr.koumare.tp1_ynov.domain.port;

import fr.koumare.tp1_ynov.domain.model.Account;
import fr.koumare.tp1_ynov.domain.model.Customer;

import java.util.List;
import java.util.Optional;

public interface AccountRepository {

    Account save(Account account);
    Optional<Account> getAccountById(Long customerId);
    List<Account> findAll();
    void deleteById(Long id);
    List<Account> findByClientId(Customer.Id clientId);

}
