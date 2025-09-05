package org.example;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        CrearArchivoRandom crearArchivoRandom = new CrearArchivoRandom();
        OrdenarArchivo ordenarArchivo = new OrdenarArchivo();

        //Creación del archivo con números aleatorios
        crearArchivoRandom.crearArchivo();

        //Creacion de archivo ordenado
        long inicio = System.nanoTime();

        ordenarArchivo.ordenar();

        long fin = System.nanoTime();

        long duracion = fin - inicio;
        System.out.println("Tiempo de ejecución: " + duracion / 1_000_000 + " ms");

    }
}