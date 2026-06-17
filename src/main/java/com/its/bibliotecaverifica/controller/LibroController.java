package com.its.bibliotecaverifica.controller;

import com.its.bibliotecaverifica.dto.LibroDTO;
import com.its.bibliotecaverifica.entity.Libro;
import com.its.bibliotecaverifica.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/libri")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @PostMapping
    public ResponseEntity<Libro> creaLibro(@RequestBody LibroDTO dto) {

        return ResponseEntity.ok(libroService.salvaLibro(dto));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Libro>> cerca(@RequestParam(required = false) String titolo,
                                             @RequestParam(required = false) String autore) {

        return ResponseEntity.ok(libroService.trovaLibri(titolo, autore));
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<Libro> cercaPerIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(libroService.trovaPerIsbn(isbn));
    }
}