package com.alura.literalura.service;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Libro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final GutendexService gutendexService;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository, GutendexService gutendexService) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.gutendexService = gutendexService;
    }

    public void buscarYGuardarLibro(String titulo) {
        Optional<Libro> libroOpt = gutendexService.buscarLibroPorTitulo(titulo);
        if (libroOpt.isPresent()) {
            Libro libro = libroOpt.get();

            Optional<Autor> autorExistente = autorRepository.findByNombreCompleto(libro.getAutor().getNombreCompleto());
            if (autorExistente.isEmpty()) {
                autorRepository.save(libro.getAutor());
            } else {
                libro.setAutor(autorExistente.get());
            }

            Optional<Libro> libroExistente = libroRepository.findByTitulo(libro.getTitulo());
            if (libroExistente.isEmpty()) {
                libroRepository.save(libro);
                System.out.println("Libro guardado: " + libro.getTitulo());
            } else {
                System.out.println("El libro ya existe en la base de datos.");
            }
        } else {
            System.out.println("No se encontró el libro con el título: " + titulo);
        }
    }

    public void listarLibros() {
        List<Libro> libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            libros.forEach(l -> System.out.println(l.getTitulo() + " - " + l.getAutor().getNombreCompleto()));
        }
    }

    public void listarAutores() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            autores.forEach(a -> System.out.println(a.getNombreCompleto()));
        }
    }
}
