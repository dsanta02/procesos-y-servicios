/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notasalumnos;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 *
 * @author Alumno Mañana
 */
public class Cliente {
    
    private Socket socketCliente;
    private DataInputStream bufferEntrada = null;
    private DataOutputStream bufferSalida = null;
    Scanner teclado = new Scanner(System.in);
    final String FIN_PROGRAMA = "salir()";
    
    public void levantarConexion(String ip, int puerto) {
        
        try {
            socketCliente = new Socket(ip, puerto);
            mostrarTxt("conextado a " + socketCliente.getInetAddress().getHostName());
        } catch (Exception e) {
            mostrarTxt("error al levantar la conexion " + e.getMessage());
        }
        
    }
    
    public static void mostrarTxt(String s){
        System.out.println(s);
    }
    
    public void abrirFlujos() {
        try {
            bufferEntrada = new DataInputStream(socketCliente.getInputStream());
            bufferSalida = new DataOutputStream(socketCliente.getOutputStream());
            bufferSalida.flush();
        } catch (IOException e) {
            mostrarTxt("error al cerrar el flujo");
        }
    }
    
}
