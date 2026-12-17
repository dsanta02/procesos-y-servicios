/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_vasos;

/**
 *
 * @author Alumno Mañana
 */

import java.util.HashMap;

public class Bar {

    public static void main(String[] args) {

        HashMap<String, Vaso> vasos = new HashMap<>();
        
        vasos.put("pepe", new Vaso()); 
        vasos.put("nacho", new Vaso());
        vasos.put("messi", new Vaso());

        HiloCamarero camarero = new HiloCamarero(vasos);

        HiloCliente cliente1 = new HiloCliente("pepe", vasos.get("pepe")); 
        HiloCliente cliente2 = new HiloCliente("nacho", vasos.get("nacho"));
        HiloCliente cliente3 = new HiloCliente("messi", vasos.get("messi"));


        cliente1.start(); 
        cliente2.start();
        cliente3.start();

        camarero.start(); 
        
        try {
            cliente1.join();
            cliente2.join();  
            cliente3.join();
            camarero.join();

        } catch (InterruptedException ex) {
            System.out.println("ERROR AL ESPERAR LOS HILOS");
            Thread.currentThread().interrupt();
        }

        System.out.println("MAIN: El programa ha terminado.");
    }
}
