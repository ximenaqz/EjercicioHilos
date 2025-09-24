/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejmeplo1hilo;

/**
 *
 * @author 2dam
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
 
public class ThreadCalculoLento extends Thread {
       
      
        public ThreadCalculoLento() {
           
        }

        @Override
        // aqui pongo el run para ejecutar el hilo
        public void run() {
         
        	doWorkOneSecond();
        }
  
        public static void doWorkOneSecond() {
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                byte[] input = "Trabajo pesado para ~1 segundo".getBytes();
                byte[] result = input;

                // Bucle calibrado a "orden de magnitud" para un portátil i7
                // (ajustable: 50_000_000 a 100_000_000 iteraciones suele dar ~1s)
                for (int i = 0; i < 80_000_000; i++) {
                    md.update(result);
                    result = md.digest();
                }

                // Usar el resultado para que el compilador no elimine el cálculo
                System.out.println("Último hash: " + (result[0] & 0xff));
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }

}
