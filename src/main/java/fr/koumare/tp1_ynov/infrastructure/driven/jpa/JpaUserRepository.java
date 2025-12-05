package fr.koumare.tp1_ynov.infrastructure.driven.jpa;

import com.github.f4b6a3.ulid.Ulid;
import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.User;
import fr.koumare.tp1_ynov.domain.model.User.Id;
import fr.koumare.tp1_ynov.domain.model.User.Login;
import fr.koumare.tp1_ynov.domain.model.User.Password;
import fr.koumare.tp1_ynov.domain.port.UserRepository;
import fr.koumare.tp1_ynov.infrastructure.driven.jpa.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaUserRepository implements UserRepository {

    private final JpaUserSpringRepository springRepository;

    private UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.id().value());                        // User.Id = String OK
        entity.setLogin(user.login().value());
        entity.setPassword(user.password().value());

        // Customer.Id = ULID → conversion en String obligatoire
        entity.setCustomerId(user.customerId().value().toString());
        return entity;
    }

    private User toDomain(UserEntity entity) {
        return new User(
                new Id(entity.getId()),                                 // String → User.Id
                new Login(entity.getLogin()),
                new Password(entity.getPassword()),

                // String → ULID → Customer.Id
                new Customer.Id(Ulid.from(entity.getCustomerId()))
        );
    }

    @Override
    public User save(User user) {
        UserEntity saved = springRepository.save(toEntity(user));
        return toDomain(saved);
    }

    @Override
    public boolean existsByLogin(Login login) {
        return springRepository.existsByLogin(login.value());
    }

    @Override
    public Optional<User> findByLogin(Login login) {
        return springRepository.findByLogin(login.value())
                .map(this::toDomain);
    }
}
