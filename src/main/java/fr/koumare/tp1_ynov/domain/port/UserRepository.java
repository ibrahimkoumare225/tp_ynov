package fr.koumare.tp1_ynov.domain.port;

import fr.koumare.tp1_ynov.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findByLogin(User.Login login);

    boolean existsByLogin(User.Login login);

    User save(User user);
}
