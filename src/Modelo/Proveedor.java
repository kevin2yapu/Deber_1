/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Proveedor {
    public int idProveedor;
    public String nombre;
    public String nombreEmpresa;
    public String telefono;
    
    public String obtenerDatosProveedor() {
    return "=== DATOS DEL PROVEEDOR ===\n" +
           "ID: " + idProveedor + "\n" +
           "Contacto: " + nombre + "\n" +
           "Empresa: " + nombreEmpresa + "\n" +
           "Teléfono: " + telefono + "\n";
}
}
