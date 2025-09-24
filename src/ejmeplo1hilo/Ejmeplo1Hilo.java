package ejmeplo1hilo;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

public class Ejmeplo1Hilo {

    public static void main(String[] args) {
        // Sin hilos, secuencial
        doWorkOneSecond();
        doWorkOneSecond();

        // Con hilos, en paralelo
        ThreadCalculoLento hilo1 = new ThreadCalculoLento();
        ThreadCalculoLento hilo2 = new ThreadCalculoLento();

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

            // ~1s aprox en un i7 (ajústalo si quieres)
            for (int i = 0; i < 80_000_000; i++) {
                md.update(result);
                result = md.digest();
            }

            System.out.println("Último hash: " + (result[0] & 0xff));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
}
