package com.its.bibliotecaverifica.service.impl;

import com.its.bibliotecaverifica.dto.LibroDTO;
import com.its.bibliotecaverifica.entity.Libro;
import com.its.bibliotecaverifica.repository.LibroRepository;
import com.its.bibliotecaverifica.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public Libro salvaLibro(LibroDTO dto) {
        Libro libro = new Libro();
        libro.setTitolo(dto.getTitolo());
        libro.setAutore(dto.getAutore());
        libro.setIsbn(dto.getIsbn());
        libro.setCategoria(dto.getCategoria());
        libro.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libro.setPrezzo(dto.getPrezzo());

        return libroRepository.save(libro);
    }

    @Override
    public List<Libro> trovaLibri(String titolo, String autore) {
        boolean hasTitolo = titolo != null && !titolo.isBlank();
        boolean hasAutore = autore != null && !autore.isBlank();

        if (hasTitolo && hasAutore) {
            return libroRepository.findByTitoloContainingIgnoreCaseAndAutoreContainingIgnoreCase(titolo, autore);
        } else if (hasTitolo) {
            return libroRepository.findByTitoloContainingIgnoreCase(titolo);
        } else if (hasAutore) {
            return libroRepository.findByAutoreContainingIgnoreCase(autore);
        }
        return libroRepository.findAll();
    }

    @Override
    public Libro trovaPerIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Libro con ISBN " + isbn + " non trovato"));
    }

    @Override
    public void eliminaLibro(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new RuntimeException("Impossibile eliminare: Libro non trovato");
        }
        libroRepository.deleteById(id);
    }
}
