package fr.koumare.tp1_ynov.domain.model;

import com.github.f4b6a3.ulid.Ulid;

import java.util.Objects;

public record User(Id id, Login login, Password password, Customer.Id customerId) {

    public User {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(login, "login is required");
        Objects.requireNonNull(password, "password is required");
        Objects.requireNonNull(customerId, "customerId is required");
    }

    public record Id(String value) {
        public Id() { this(Ulid.fast().toString()); }
    }

    public record Login(String value) {
        public Login {
            Objects.requireNonNull(value, "login is required");
        }
    }

    public record Password(String value) {
        public Password {
            Objects.requireNonNull(value, "password is required");
        }
    }
}
