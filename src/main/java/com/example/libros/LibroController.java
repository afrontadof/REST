package com.example.libros;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroRepository repositorio;

    public LibroController(LibroRepository repositorio) {
        this.repositorio = repositorio;
    }

    // GET /api/libros -> todos los libros
    @GetMapping
    public List<Libro> listar() {
        return repositorio.findAll();
    }

    // POST /api/libros -> registra un libro nuevo; el id lo genera la BD
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Libro crear(@RequestBody Libro nuevo) {
        if (esVacio(nuevo.getTitulo()) || esVacio(nuevo.getAutor()) || esVacio(nuevo.getIsbn())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "titulo, autor e isbn son obligatorios");
        }
        // Se crea un objeto nuevo para ignorar cualquier "id" enviado por el cliente
        return repositorio.save(new Libro(nuevo.getTitulo(), nuevo.getAutor(), nuevo.getIsbn()));
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.isBlank();
    }
}
