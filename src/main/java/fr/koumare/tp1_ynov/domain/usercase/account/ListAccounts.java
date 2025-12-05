package fr.koumare.tp1_ynov.domain.usercase.account;



import fr.koumare.tp1_ynov.domain.model.Account;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.port.AccountRepository;

import java.util.List;

public class ListAccounts {
    private final AccountRepository accountRepository;

    public ListAccounts(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> forClient(Customer.Id clientId) {
        return accountRepository.findByClientId(clientId);
    }
}
