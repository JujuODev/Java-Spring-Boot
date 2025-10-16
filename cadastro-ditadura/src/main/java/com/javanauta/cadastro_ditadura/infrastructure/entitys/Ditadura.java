package com.javanauta.cadastro_ditadura.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "ditadura")
@Entity
public class Ditadura {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "nome", unique = true)
    private String nome;

    @Column(name = "pais")
    private String pais;

    @Column(name = "lider")
    private String lider;


}
