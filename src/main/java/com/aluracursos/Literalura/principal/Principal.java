package com.aluracursos.Literalura.principal;
import com.aluracursos.Literalura.dto.DatosLibro;
import com.aluracursos.Literalura.dto.DatosRespuesta;
import com.aluracursos.Literalura.model.Libro;
import com.aluracursos.Literalura.repository.LibroRepository;
import com.aluracursos.Literalura.service.ConsumoAPI;
import com.aluracursos.Literalura.service.ConvierteDatos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;


@Component
public class Principal {

    private Scanner teclado = new Scanner(System.in);

    public void mostrarMenu(){

        int opcion = -1;

        while(opcion != 0){

            System.out.println("""
                    1 - Buscar libro por título
                    2 - Listar libros
                    3 - Listar libros por idioma
                    0 - Salir
                    """);

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion){

                case 1:
                    buscarLibro();
                    break;

                case 2:
                    listarLibros();
                    break;

                case 3:
                    listarPorIdioma();
                    break;

                case 0:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void buscarLibro(){

        System.out.println("Escribe el nombre del libro:");
        String titulo = teclado.nextLine();
        String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");
        ConsumoAPI consumoAPI = new ConsumoAPI();
        String json = consumoAPI.obtenerDatos(url);
        ConvierteDatos conversor = new ConvierteDatos();

        DatosRespuesta datos = conversor.obtenerDatos(json, DatosRespuesta.class);

        Optional<DatosLibro> libroBuscado = datos.results().stream().findFirst();

        if(libroBuscado.isPresent()){

            System.out.println("Libro encontrado:");
            System.out.println(libroBuscado.get());

        }else{
            System.out.println("Libro no encontrado");
        }
    }
    @Autowired
    private LibroRepository libroRepository;
    private void listarLibros(){


        List<Libro> libros = libroRepository.findAll();

        libros.forEach(System.out::println);
    }

    private void listarPorIdioma(){

        System.out.println("Ingrese idioma (en, es, fr):");

        String idioma = teclado.nextLine();

        List<Libro> libros = libroRepository.findByIdioma(idioma);

        libros.forEach(System.out::println);
    }

}