package fr.koumare.tp1_ynov.domain.usercase.user;

import fr.koumare.tp1_ynov.domain.model.User;
import fr.koumare.tp1_ynov.domain.model.User.Login;
import fr.koumare.tp1_ynov.domain.port.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class FindUser {

    private final UserRepository userRepository;

    public Optional<User> findByLogin(Login login) {
        return userRepository.findByLogin(login);
    }
}
