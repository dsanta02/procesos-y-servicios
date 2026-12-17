/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_vasos;

/**
 *
 * @author Alumno Mañana
 */

public class HiloCliente extends Thread {

    private String nombre;
    private Vaso vaso;

    public HiloCliente(String nombre, Vaso vaso) {
        this.nombre = nombre;
        this.vaso = vaso;
    }

    //aqui no recorremos como en cmaarero por que los vasos
    //ya estan asignados en el constructor
    
    @Override
    public void run() {
        

        synchronized (vaso) {
           
                // Si está vacío, esperar al camarero.
            while (vaso.consultarVeces() <= 3) {
                if (!vaso.estaLLeno()) { // cuando el vaso está VACIO:
                    System.out.println("\nEL CLIENTE " + nombre + " DICE QUE EL VASO ESTA VACIO");
                    vaso.notify(); // notificar al Scheduler que levante al hilo camarero.
                    try {
                        vaso.wait(); // el hilo cliente se pone en espera.
                    } catch (InterruptedException ex) {
                        System.out.println(ex);
                    }
                } else { // cuando el vaso está LLENO: 
                    System.out.println("\n>>>> " + vaso.consultarVeces() +
                            " >>>> EL CLIENTE " + nombre + " SE BEBE EL VASO ... GLU-GLU-GLU .. HIP!!!");
                    vaso.vaciarVaso();
                    vaso.incrementarVeces(); // ES EL CLIENTE EL QUE INCREMENTA LAS VECES.
                    vaso.retardar();
                }
            }
            
            System.out.println("Cliente " + nombre + " termina.");
            vaso.notifyAll();
        }
    }
}

