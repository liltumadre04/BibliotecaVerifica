package com.its.bibliotecaverifica.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titolo;
    private String autore;
    @Column(unique = true)
    private String isbn;
    private String categoria;
    private Integer annoPubblicazione;
    private Double prezzo;
}