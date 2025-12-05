package fr.koumare.tp1_ynov.domain.usercase.user;

import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.User;
import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import fr.koumare.tp1_ynov.domain.model.User.Login;
import fr.koumare.tp1_ynov.domain.model.User.Password;
import fr.koumare.tp1_ynov.domain.port.UserRepository;
import fr.koumare.tp1_ynov.domain.usercase.customer.CreateCustomer;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateUser {

    private final UserRepository userRepository;
    private final CreateCustomer createCustomer;

    public User create(Login login, Password password, Name lastName, Name firstName) {
        if (userRepository.existsByLogin(login)) {
            throw new UserAlreadyExistsException(login);
        }

        Customer customer = createCustomer.create(lastName, firstName);
        User.Id userId = new User.Id();

        return userRepository.save(new User(userId, login, password, customer.id()));
    }

    public static class UserAlreadyExistsException extends RuntimeException {
        public UserAlreadyExistsException(Login login) {
            super("User already exists: " + login.value());
        }
    }
}
