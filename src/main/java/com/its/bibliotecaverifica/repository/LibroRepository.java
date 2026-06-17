package com.its.bibliotecaverifica.repository;

import com.its.bibliotecaverifica.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTitoloContainingIgnoreCase(String titolo);
    List<Libro> findByAutoreContainingIgnoreCase(String autore);
    List<Libro> findByTitoloContainingIgnoreCaseAndAutoreContainingIgnoreCase(String titolo, String autore);
    Optional<Libro> findByIsbn(String isbn);
}
