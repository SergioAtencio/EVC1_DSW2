package com.example.demo.controller;

import com.example.demo.dto.LibroDTO;
import com.example.demo.entity.Libro;
import com.example.demo.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController{

    private final LibroService libroService;


    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }


    @GetMapping
    public ResponseEntity<List<Libro>> listarTodos() {
        return ResponseEntity.ok(libroService.listarTodos());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerPorId(id));
    }


    @PostMapping
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody LibroDTO dto) {

        Libro libro = new Libro();
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setStock(dto.getStock());
        libro.setPrecio(dto.getPrecio());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(libroService.guardar(libro));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(
            @PathVariable Long id,
            @Valid @RequestBody LibroDTO dto) {

        Libro libro = new Libro();
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setStock(dto.getStock());
        libro.setPrecio(dto.getPrecio());

        return ResponseEntity.ok(libroService.actualizar(id, libro));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/autor/{autor}")
    public ResponseEntity<List<Libro>> buscarPorAutor(@PathVariable String autor) {
        return ResponseEntity.ok(libroService.buscarPorAutor(autor));
    }


    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<Libro> buscarPorIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(libroService.buscarPorIsbn(isbn));
    }

    //Buscar libros con stock mayor a X
    @GetMapping("/stock/{stock}")
    public ResponseEntity<List<Libro>> buscarPorStock(@PathVariable Integer stock) {
        return ResponseEntity.ok(libroService.buscarPorStock(stock));
    }
}
