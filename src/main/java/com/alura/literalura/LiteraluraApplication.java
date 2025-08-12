package com.alura.literalura;

import com.alura.literalura.service.LibroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	private final LibroService libroService;

	public LiteraluraApplication(LibroService libroService) {
		this.libroService = libroService;
	}

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner scanner = new Scanner(System.in);
		int opcion;

		do {
			System.out.println("\n=== MENÚ ===");
			System.out.println("1. Buscar y guardar libro");
			System.out.println("2. Listar libros");
			System.out.println("3. Listar autores");
			System.out.println("0. Salir");
			System.out.print("Opción: ");
			opcion = scanner.nextInt();
			scanner.nextLine();

			switch (opcion) {
				case 1 -> {
					System.out.print("Ingrese título: ");
					String titulo = scanner.nextLine();
					libroService.buscarYGuardarLibro(titulo);
				}
				case 2 -> libroService.listarLibros();
				case 3 -> libroService.listarAutores();
				case 0 -> System.out.println("Saliendo...");
				default -> System.out.println("Opción inválida");
			}
		} while (opcion != 0);
	}
}

