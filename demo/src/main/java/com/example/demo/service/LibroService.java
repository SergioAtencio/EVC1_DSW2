package com.example.demo.service;

import com.example.demo.entity.Libro;
import com.example.demo.exception.LibroNotFoundException;
import com.example.demo.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }


    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }


    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() ->
                        new LibroNotFoundException("Libro no encontrado con ID: " + id)
                );
    }

    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    public Libro actualizar(Long id, Libro libro) {
        Libro existente = libroRepository.findById(id)
                .orElseThrow(() ->
                        new LibroNotFoundException("No se puede actualizar. Libro no encontrado con ID: " + id)
                );

        existente.setTitulo(libro.getTitulo());
        existente.setAutor(libro.getAutor());
        existente.setIsbn(libro.getIsbn());
        existente.setAnioPublicacion(libro.getAnioPublicacion());
        existente.setStock(libro.getStock());
        existente.setPrecio(libro.getPrecio());

        return libroRepository.save(existente);
    }

    public void eliminar(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new LibroNotFoundException("No se puede eliminar. Libro no encontrado con ID: " + id);
        }
        libroRepository.deleteById(id);
    }

    //Buscar por autor
    public List<Libro> buscarPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }

    //Buscar por ISBN
    public Libro buscarPorIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new LibroNotFoundException("Libro no encontrado con ISBN: " + isbn)
                );
    }

    //Buscar libros con stock mayor a un valor
    public List<Libro> buscarPorStock(Integer stock) {
        return libroRepository.findByStockGreaterThan(stock);
    }

}
