package com.tp.tp19voiture.entities;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Client {
    private Long id;
    private String nom;
    private Float age;
}
