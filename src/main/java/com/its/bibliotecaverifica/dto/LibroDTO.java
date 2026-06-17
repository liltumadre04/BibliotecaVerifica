package com.its.bibliotecaverifica.dto;

import lombok.Data;

@Data
public class LibroDTO {
    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;
    private Integer annoPubblicazione;
    private Double prezzo;
}