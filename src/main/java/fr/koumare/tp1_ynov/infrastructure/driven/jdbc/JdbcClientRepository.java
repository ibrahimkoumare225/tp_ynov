package fr.koumare.tp1_ynov.infrastructure.driven.jdbc;

import fr.koumare.tp1_ynov.domain.model.Customer;
import fr.koumare.tp1_ynov.domain.model.Customer.Id;
import fr.koumare.tp1_ynov.domain.model.Customer.Name;
import fr.koumare.tp1_ynov.domain.port.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcClientRepository implements CustomerRepository {

    private static final Logger logger = LoggerFactory.getLogger(JdbcClientRepository.class);
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public JdbcClientRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Customer> MAPPER = (rs, rowNum) -> {
        Id id = Id.from(rs.getString("id"));
        Name last = new Name(rs.getString("last_name"));
        Name first = new Name(rs.getString("first_name"));
        return new Customer(id, last, first);
    };

    @Override
    public List<Customer> findAll() {
        logger.debug("Retrieving all clients from database");
        return jdbcTemplate.query(
                "SELECT id, last_name, first_name FROM clients ORDER BY last_name, first_name",
                MAPPER
        );
    }

    @Override
    public Customer add(Customer customer) {
        int updated = jdbcTemplate.update(
                "INSERT INTO clients (id, last_name, first_name) " +
                        "VALUES (:id, :last_name, :first_name) " +
                        "ON CONFLICT (id) DO NOTHING",
                Map.of(
                        "id", customer.id().value().toString(),
                        "last_name", customer.lastName().value(),
                        "first_name", customer.firstName().value()
                )
        );
        logger.debug("Saved customer {} {} with id {} (rows updated={})",
                customer.firstName(), customer.lastName(), customer.id(), updated);
        return customer;
    }

    @Override
    public boolean existsBy(Name lastName, Name firstName) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM clients " +
                        "WHERE lower(last_name) = lower(:last_name) " +
                        "AND lower(first_name) = lower(:first_name)",
                Map.of(
                        "last_name", lastName.value(),
                        "first_name", firstName.value()
                ),
                Integer.class
        );
        return count != null && count > 0;
    }

    @Override
    public boolean existsById(Id clientId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM clients WHERE id = :id",
                Map.of("id", clientId.value().toString()),
                Integer.class
        );
        return count != null && count > 0;
    }

    // ⭐⭐⭐ Méthode manquante : essentielle pour GET /api/customers/{id}
    @Override
    public Optional<Customer> findById(Id clientId) {
        logger.debug("Searching customer by id {}", clientId.value());

        try {
            Customer customer = jdbcTemplate.queryForObject(
                    "SELECT id, last_name, first_name FROM clients WHERE id = :id",
                    Map.of("id", clientId.value().toString()),
                    MAPPER
            );
            return Optional.ofNullable(customer);
        } catch (Exception ex) {
            logger.warn("Customer {} not found", clientId.value());
            return Optional.empty();
        }
    }
}
