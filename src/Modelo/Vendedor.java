/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Vendedor {
    public int idVendedor;
    public String nombre;
    public String apellido;
    public double comision;
    public double sueldoBase;
    
    public String obtenerDatosVendedor() {
    return "=== DATOS DEL VENDEDOR ===\n" +
           "ID: " + idVendedor + "\n" +
           "Nombre: " + nombre + " " + apellido + "\n" +
           "Sueldo Base: $" + sueldoBase + "\n" +
           "Comisión: $" + comision + "\n";
}
}
