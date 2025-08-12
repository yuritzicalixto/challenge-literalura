package com.alura.literalura.service;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Libro;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class GutendexService {

    private static final String API_URL = "https://gutendex.com/books?search=";

    public Optional<Libro> buscarLibroPorTitulo(String titulo) {
        RestTemplate restTemplate = new RestTemplate();

        // Ejemplo simplificado (aquí deberías mapear JSON a objetos reales)
        // Por ahora devuelve un libro de prueba
        Autor autor = new Autor("Autor", "Desconocido", 1900, null);
        Libro libro = new Libro(titulo, "es", 100, autor);

        return Optional.of(libro);
    }
}
