/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_1;

import java.io.IOException;

/**
 *
 * @author Alumno Mañana
 */
public class MainCliente {
    
        public static void main(String[] args) throws IOException
    {
        sockets2.Cliente cli = new sockets2.Cliente(); //Se crea el cliente

        System.out.println("Iniciando cliente\n");
        cli.startClient(); //Se inicia el cliente
    }
    
}
