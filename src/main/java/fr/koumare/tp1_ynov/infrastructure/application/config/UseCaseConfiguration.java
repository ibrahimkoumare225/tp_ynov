package fr.koumare.tp1_ynov.infrastructure.application.config;


import fr.koumare.tp1_ynov.domain.port.AccountRepository;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import fr.koumare.tp1_ynov.domain.port.StockRepository;
import fr.koumare.tp1_ynov.domain.port.UserRepository;
import fr.koumare.tp1_ynov.domain.usercase.account.CreateAccount;
import fr.koumare.tp1_ynov.domain.usercase.account.ListAccounts;
import fr.koumare.tp1_ynov.domain.usercase.customer.CreateCustomer;
import fr.koumare.tp1_ynov.domain.usercase.customer.ExistsCustomer;
import fr.koumare.tp1_ynov.domain.usercase.customer.GetCustomer;
import fr.koumare.tp1_ynov.domain.usercase.customer.ListCustomer;

import fr.koumare.tp1_ynov.domain.usercase.stock.ListStocks;
import fr.koumare.tp1_ynov.domain.usercase.user.CreateUser;
import fr.koumare.tp1_ynov.domain.usercase.user.FindUser;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class UseCaseConfiguration {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public ListCustomer listCustomersUseCase() {
        return new ListCustomer(customerRepository);
    }

    @Bean
    public ExistsCustomer existsCustomerUseCase() {
        return new ExistsCustomer(customerRepository);
    }

    @Bean
    public CreateCustomer createCustomertUseCase() {
        return new CreateCustomer(customerRepository);
    }

    @Bean
    public ListAccounts listAccountsUseCase() {
        return new ListAccounts(accountRepository);
    }

    @Bean
    public CreateAccount createAccountUseCase() {
        return new CreateAccount(accountRepository, customerRepository);
    }

    @Bean
    public CreateUser createUserUseCase(CreateCustomer createCustomer) { // injection par param
        return new CreateUser(userRepository, createCustomer);
    }

    @Bean
    public FindUser findUser(UserRepository userRepository) {
        return new FindUser(userRepository);
    }

    @Bean
    public GetCustomer getCustomer(CustomerRepository repo) {
        return new GetCustomer(repo);
    }

    @Bean
    public ListStocks listStocksUseCase(StockRepository stockRepository) {
        return new ListStocks(stockRepository);
    }


}