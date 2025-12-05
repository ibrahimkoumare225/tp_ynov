package fr.koumare.tp1_ynov.infrastructure.driven.jpa.entity;

import fr.koumare.tp1_ynov.domain.model.enums.TypeAccounts;
import jakarta.persistence.*;
import lombok.*;
@Table(name = "accounts")
@Entity
@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountEntity {
        @Id
        private String id;

        @Column(name = "customerid")
        private String customerid;

        private String nom;

        private Double balance;

        @Enumerated(EnumType.STRING)
        private TypeAccounts type;

        private long amountCents;


}
