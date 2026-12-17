/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_vasos;

/**
 *
 * @author Alumno Mañana
 */

public class Vaso {

    private boolean lleno;
    private int veces;
    private final long retardo = 3000;

    public Vaso() {
        lleno = false;
        veces = 1;
    }

    public boolean estaLLeno() {
        return lleno;
    }

    public void llenarVaso() {
        lleno = true;
    }

    public void vaciarVaso() {
        lleno = false;
    }

    public void incrementarVeces() {
        veces++;
    }

    public int consultarVeces() {
        return veces;
    }

    public void retardar() {
        try {
            Thread.sleep(retardo);
        } catch (InterruptedException ex) {
            System.out.println(ex);
            Thread.currentThread().interrupt();
        }
    }
}

