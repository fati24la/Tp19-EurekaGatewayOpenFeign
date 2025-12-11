package com.tp.tp19voiture.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Voiture {

    @Id
    @GeneratedValue
    private Long id;

    private String marque;
    private String matricule;
    private String model;

    @Column(name = "id_client")  // colonne en base
    private Long clientId;       // nom propre côté Java

    @Transient
    private Client client; // rempli via Feign, non persisté
}
