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
public class MainServidor {
    

    public static void main(String[] args) throws IOException
    {
        sockets2.Servidor serv = new sockets2.Servidor(); //Se crea el servidor

        System.out.println("Iniciando servidor\n");
        serv.startServer(); //Se inicia el servidor
    }
}