// File: src/ejmeplo1hilo/EjercicioCalculoImagen.java
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejmeplo1hilo;

public class EjercicioCalculoImagen {

    public static void main(String[] args) {
        String ruta = (args.length >= 1)
                ? args[0]
                : "C:\\Users\\2dam\\Downloads\\simple.jpg";

        procesarArchivo hilo = new procesarArchivo(ruta);
        hilo.start();

        try {
            hilo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Interrumpido: " + e.getMessage());
        }

        System.out.println("Procesamiento terminado.");
        // Nota: el tamaño del archivo se imprime dentro del hilo según tu método.
    }
}
