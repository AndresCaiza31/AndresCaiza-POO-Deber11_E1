package com.POO.Deber11_E1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private List<Libro> libros = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos() {
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return libros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .map(libro -> new ResponseEntity<>(libro, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>> buscar(@RequestParam String autor,
                                              @RequestParam(required = false) Integer anio) {
        List<Libro> filtrados = libros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .filter(l -> anio == null || l.getAnioPublicacion().equals(anio))
                .collect(Collectors.toList());

        return new ResponseEntity<>(filtrados, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro libro) {
        libros.add(libro);
        return new ResponseEntity<>(libro, HttpStatus.CREATED);
    }
}