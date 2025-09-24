package ejmeplo1hilo;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;


//implemento el runeable 
public class ejemplo2hilo implements Runnable {

    // hago el run 
    @Override
    public void run() {
        doWorkOneSecond();
    }

    public static void main(String[] args) {
        
        // pasas el parametro del constructor 
        // Creamos instancias de la tarea
        Thread hilo1 = new Thread(new ejemplo2hilo());
        Thread hilo2 = new Thread(new ejemplo2hilo());

        // Arrancamos los hilos
        hilo1.start();
        hilo2.start();

        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    
    
    public static void doWorkOneSecond() {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] input = "Trabajo pesado para ~1 segundo".getBytes(StandardCharsets.UTF_8);
            byte[] result = input;

            for (int i = 0; i < 80_000_000; i++) {
                md.update(result);
                result = md.digest();
            }

            System.out.println("Último hash: " + (result[0] & 0xff)
                               + " | Hilo: " + Thread.currentThread().getName());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
}
