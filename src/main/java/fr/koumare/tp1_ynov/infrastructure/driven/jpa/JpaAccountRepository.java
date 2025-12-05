package fr.koumare.tp1_ynov.infrastructure.driven.jpa;

import fr.koumare.tp1_ynov.domain.model.Account.Name;
import fr.koumare.tp1_ynov.domain.model.Account.Id;
import fr.koumare.tp1_ynov.domain.model.Account;
import fr.koumare.tp1_ynov.domain.model.Amount;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.enums.TypeAccounts;
import fr.koumare.tp1_ynov.domain.port.AccountRepository;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import fr.koumare.tp1_ynov.infrastructure.driven.jpa.entity.AccountEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaAccountRepository implements AccountRepository {

    private final JpaAccountSpringRepository jpaRepo;
    private final CustomerRepository customerRepository;

    @Override
    public Account save(Account account) {
        AccountEntity entity = toEntity(account);
        AccountEntity saved = jpaRepo.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Account> getAccountById(Long id) {
        return jpaRepo.findById(id).map(this::toDomain);
    }

    @Override
    public List<Account> findAll() {
        return jpaRepo.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public List<Account> findByClientId(Customer.Id clientId) {
        return jpaRepo.findAccountByCustomeridIgnoreCase(clientId.value().toString())
                .stream().map(this::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }

    private AccountEntity toEntity(Account account) {
        AccountEntity entity = new AccountEntity();
        entity.setId(account.id().value().toString());
        entity.setCustomerid(account.clientId().value().toString());
        entity.setNom(account.name().value());
        entity.setType(account.type());
        entity.setAmountCents(account.amount().value());
        return entity;
    }

    private Account toDomain(AccountEntity entity) {
        return new Account(
                Id.from(entity.getId()),
                Customer.Id.from(entity.getCustomerid()),
                new Name(entity.getNom()),
                entity.getType(),
                Amount.fromCents(entity.getAmountCents())
        );
    }
}