/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */

 


public class Main {
     public static void main(String[] args) {
         Producto p1=new Producto();
         p1.idProducto=1;
         p1.nombre="Leche";
         p1.precio=2.50;
         p1.stock=10;
         
         // Objeto 2
        Producto p2 = new Producto();
        p2.idProducto = 2;
        p2.nombre = "Pan Integral";
        p2.precio = 1.80;
        p2.stock = 25;

        // Objeto 3
        Producto p3 = new Producto();
        p3.idProducto = 3;
        p3.nombre = "Arroz 1kg";
        p3.precio = 3.20;
        p3.stock = 40;

        // Objeto 4
        Producto p4 = new Producto();
        p4.idProducto = 4;
        p4.nombre = "Café Molido";
        p4.precio = 5.50;
        p4.stock = 15;
        
         // Objeto 5
        Producto p5 = new Producto();
        p5.idProducto = 5;
        p5.nombre = "Aceite de Oliva";
        p5.precio = 8.90;
        p5.stock = 12;
        
        /////Cliente
        Cliente c1=new Cliente();
        c1.idCliente=1;
        c1.nombre= "Carlos";
        c1.apellido="Loyo";
        c1.correo="123loyo@gmail.com";
        
        // Objeto 2
        Cliente c2 = new Cliente();
        c2.idCliente = 2;
        c2.nombre = "Ana";
        c2.apellido = "Martínez";
        c2.correo = "ana.mtz@gmail.com";

        // Objeto 3
        Cliente c3 = new Cliente();
        c3.idCliente = 3;
        c3.nombre = "Luis";
        c3.apellido = "Fernández";
        c3.correo = "luisfer99@gmail.com";

        // Objeto 4
        Cliente c4 = new Cliente();
        c4.idCliente = 4;
        c4.nombre = "Sofía";
        c4.apellido = "Rodríguez";
        c4.correo = "sofia_rod@gmail.com";

        // Objeto 5
        Cliente c5 = new Cliente();
        c5.idCliente = 5;
        c5.nombre = "Pedro";
        c5.apellido = "Gómez";
        c5.correo = "pgomez_ventas@gmail.com";
        
        
        /////PROVEEDOR
        
        Proveedor pr1=new Proveedor();
        pr1.idProveedor=1;
        pr1.nombre="Rodrigo";
        pr1.nombreEmpresa="ceboola";
        pr1.telefono="0999856436";
        
        // Objeto 2
        Proveedor pr2 = new Proveedor();
        pr2.idProveedor = 2;
        pr2.nombre = "Marta";
        pr2.nombreEmpresa = "Lácteos del Valle";
        pr2.telefono = "0987654321";

        // Objeto 3
        Proveedor pr3 = new Proveedor();
        pr3.idProveedor = 3;
        pr3.nombre = "Carlos";
        pr3.nombreEmpresa = "Distribuidora San Juan";
        pr3.telefono = "0991234567";

        // Objeto 4
        Proveedor pr4 = new Proveedor();
        pr4.idProveedor = 4;
        pr4.nombre = "Elena";
        pr4.nombreEmpresa = "Corporación Transmeza";
        pr4.telefono = "0960987654";

        // Objeto 5
        Proveedor pr5 = new Proveedor();
        pr5.idProveedor = 5;
        pr5.nombre = "Jorge";
        pr5.nombreEmpresa = "TecnoAbastos";
        pr5.telefono = "0954321098";
        
        /////VENDEDOR
        Vendedor v1=new Vendedor();
        v1.idVendedor=11;
        v1.nombre="Acxel";
        v1.apellido="Castro";
        v1.sueldoBase=800;
        v1.comision=300;
        
        // Objeto 2
        Vendedor v2 = new Vendedor();
        v2.idVendedor = 12;
        v2.nombre = "Laura";
        v2.apellido = "Mendoza";
        v2.sueldoBase = 850;
        v2.comision = 250;

        // Objeto 3
        Vendedor v3 = new Vendedor();
        v3.idVendedor = 13;
        v3.nombre = "Christian";
        v3.apellido = "Paredes";
        v3.sueldoBase = 800;
        v3.comision = 400;

        // Objeto 4
        Vendedor v4 = new Vendedor();
        v4.idVendedor = 14;
        v4.nombre = "Camila";
        v4.apellido = "Silva";
        v4.sueldoBase = 900;
        v4.comision = 150;

        // Objeto 5
        Vendedor v5 = new Vendedor();
        v5.idVendedor = 15;
        v5.nombre = "Diego";
        v5.apellido = "Torres";
        v5.sueldoBase = 750;
        v5.comision = 500;

     
        System.out.println(p1.obtenerDatosProducto());
        System.out.println(c1.obtenerDatosCliente());
        System.out.println(pr1.obtenerDatosProveedor());
        System.out.println(v1.obtenerDatosVendedor());
     } 
}
