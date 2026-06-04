/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Producto {
    public int idProducto;
    public String nombre;
    public double precio;
    public int stock;
    
    public String obtenerDatosProducto() {
    return "=== DATOS DEL PRODUCTO ===\n" +
           "ID: " + idProducto + "\n" +
           "Nombre: " + nombre + "\n" +
           "Precio: $" + precio + "\n" +
           "Stock: " + stock + " unidades\n";
}
    }

