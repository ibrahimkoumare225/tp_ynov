package fr.koumare.tp1_ynov.infrastructure.driving.rest;

import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.User;
import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import fr.koumare.tp1_ynov.domain.model.User.Login;
import fr.koumare.tp1_ynov.domain.model.User.Password;
import fr.koumare.tp1_ynov.domain.usercase.user.CreateUser;
import fr.koumare.tp1_ynov.domain.usercase.user.FindUser;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.AuthResponse;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.LoginRequest;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.dto.RegisterRequest;
import fr.koumare.tp1_ynov.infrastructure.driving.rest.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;
import java.util.Map;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final CreateUser createUser;
    private final FindUser findUser;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    @ResponseStatus(CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        var login = new Login(request.login());

        // Vérifie que le login n'existe pas déjà
        findUser.findByLogin(login).ifPresent(u -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Login already exists");
        });

        var encodedPassword = new Password(passwordEncoder.encode(request.password()));
        var lastName = new Name(request.lastName());
        var firstName = new Name(request.firstName());

        User user = createUser.create(login, encodedPassword, lastName, firstName);

        String token = jwtService.generate(
                user.id().value().toString(),        // ✔️ ULID converti en String
                Map.of(
                        "login", user.login().value(),
                        "customerId", user.customerId().value().toString()  // ✔️ ULID → String
                )
        );

        return new AuthResponse(
                token,
                user.login().value(),
                user.customerId().value().toString()  // ✔️ ULID → String
        );
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        var login = new Login(request.login());

        User user = findUser.findByLogin(login)
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(request.password(), user.password().value())) {
            throw new ResponseStatusException(UNAUTHORIZED, "Invalid credentials");
        }

        String token = jwtService.generate(
                user.id().value().toString(),          // ✔️ ULID → String
                Map.of(
                        "login", user.login().value(),
                        "customerId", user.customerId().value().toString()   // ✔️ ULID → String
                )
        );

        return new AuthResponse(
                token,
                user.login().value(),
                user.customerId().value().toString()  // ✔️ ULID → String
        );
    }
}
