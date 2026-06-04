/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Cliente {
     public  int idCliente;
     public  String nombre;
     public  String apellido;
     public  String correo;
     
     
     public String obtenerDatosCliente() {
    return "=== DATOS DEL CLIENTE ===\n" +
           "ID: " + idCliente + "\n" +
           "Nombre Completo: " + nombre + " " + apellido + "\n" +
           "Correo: " + correo + "\n";
}
}
