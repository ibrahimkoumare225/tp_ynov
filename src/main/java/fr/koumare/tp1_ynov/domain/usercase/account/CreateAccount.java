package fr.koumare.tp1_ynov.domain.usercase.account;


import fr.koumare.tp1_ynov.domain.model.Account;
import fr.koumare.tp1_ynov.domain.model.Account.Name;
import fr.koumare.tp1_ynov.domain.model.Amount;
import fr.koumare.tp1_ynov.domain.model.enums.TypeAccounts;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.port.AccountRepository;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;

public class CreateAccount {
    private final AccountRepository accountRepository;
    private final CustomerRepository clientRepository;

    public CreateAccount(AccountRepository accountRepository, CustomerRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account create(Customer.Id customerId, Name name, TypeAccounts type, Amount amount) {
        if (!clientRepository.existsById(customerId)) {
            throw new ClientNotFoundException(customerId);
        }
        Account toSave = new Account(new Account.Id(), customerId, name, type, amount);
        return accountRepository.save(toSave);
    }

    public static class ClientNotFoundException extends RuntimeException {
        public ClientNotFoundException(Customer.Id clientId) {
            super("Client not found: " + clientId.value().toString());
        }
    }
}
