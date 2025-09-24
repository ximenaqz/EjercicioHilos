 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejmeplo1hilo;

import java.io.FileInputStream;
import java.io.IOException;

public class procesarArchivo extends Thread {

    public final String ruta;

    public procesarArchivo(String ruta) {
        this.ruta = ruta;
    }

    @Override
    public void run() {
        // Llama al método tal cual lo diste
        procesarArchivo(ruta);
    }

    // == MÉTODO EXACTO DEL ENUNCIADO ==
    public static void procesarArchivo(String nombreArchivo)
    {
        try (FileInputStream fis = new FileInputStream(nombreArchivo))
        {
            int byteLeido;
            int contador = 0;
            System.out.println(nombreArchivo + " abierto");
            // Lee el archivo byte a byte
            while ((byteLeido = fis.read()) != -1)
                contador++;
            System.out.println("Archivo " + nombreArchivo + " tiene " + contador + " bytes.");
        } catch (IOException e) {
            System.err.println("Error al procesar el archivo: " + e.getMessage());
        }
    }
}
