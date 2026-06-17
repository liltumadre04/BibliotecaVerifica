package com.its.bibliotecaverifica.service;

import com.its.bibliotecaverifica.dto.LibroDTO;
import com.its.bibliotecaverifica.entity.Libro;

import java.util.List;

public interface LibroService {
    Libro salvaLibro(LibroDTO libroDTO);

    List<Libro> trovaLibri(String titolo, String autore);

    Libro trovaPerIsbn(String isbn);

    void eliminaLibro(Long id);
}
