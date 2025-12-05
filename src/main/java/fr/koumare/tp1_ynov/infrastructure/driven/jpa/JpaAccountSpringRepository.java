package fr.koumare.tp1_ynov.infrastructure.driven.jpa;


import fr.koumare.tp1_ynov.infrastructure.driven.jpa.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface JpaAccountSpringRepository extends JpaRepository<AccountEntity, Long> {

    List<AccountEntity> findAccountByCustomeridIgnoreCase(String customerid);

}
