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

public class HiloCamarero extends Thread {

    private HashMap<String, Vaso> vasos;

    public HiloCamarero(HashMap<String, Vaso> vasos) {
        this.vasos = vasos;
    }

    @Override
    public void run() {

        //aqui tenemos que recorrer los valores clave
        
        for (String nombre : vasos.keySet()) {

            //cojemos el nombre de cada vaso
            Vaso vaso = vasos.get(nombre);

            synchronized (vaso) { //y lo sincronizamos para hacer con cada vaso diferente

            while (vaso.consultarVeces() <= 3) {
                // si el vaso está lleno, el camareno no debe volverlo a llenar,
                // luego se está quieto, se espera (waiting), e indica al planificador,
                // el Scheduler, que ya no necesita usar el recurso compartido:
                if (vaso.estaLLeno()) {
                    System.out.println("\nEL CAMARERO DICE QUE EL VASO ESTA LLENO");                    
                    vaso.notify(); // 1. invocar notify sobre vaso para avisar al planificador.
                    try {
                        vaso.wait(); // 2. invocar wait sobre vaso para entrar en estado de espera.
                                     // WAIT A DIFERENCIA DE SLEEP, SÍ SUELTA LA LLAVE.   
                                     // SE DEBE SIEMPRE NOTIFICAR PRIMERO Y HACER WAIT DESPUÉS.
                    } catch (InterruptedException ex) { // wait puede lanzar InterruptedException.
                        System.out.println(ex);
                    }
                } else {
                    // si el vaso está vacio:
                    System.out.println("\n>>>> " + vaso.consultarVeces() + 
                            " >>>> EL CAMARERO LLENA EL VASO ... PARA ALIVIAR LAS PENAS!!!");
                    vaso.llenarVaso(); // cambiar el estado de la propiedad lleno de vaso.
                    vaso.retardar(); // provocar un retardo sleep (no suelta la llave).
                    
                    // Sera el hilo cliente el que al vaciar el vaso incrementará el
                    // número de veces (podríamos haber elegido al camarero para hacerlo).
                }
            }

                System.out.println("Cliente " + nombre + " atendido.");
            }
        }

        System.out.println("El camarero termina.");
    }
}


