package com.carmen.producto;

public class DisenoClaseProducto {

    public static void main(String[] args) {

        Producto p1 = new Producto("Teclado", 25.50, 10);
        Producto p2 = new Producto("Monitor", 150.00, 5);

        System.out.println("OBJETO 1");
        p1.mostrarInformacion();

        System.out.println("----------------");

        System.out.println("OBJETO 2");
        p2.mostrarInformacion();

        System.out.println("----------------");
        System.out.println("PRUEBA DE DATO INVALIDO");

        try {
            p1.setPrecio(-10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Precio conservado: $" 
                           + p1.getPrecio());

        System.out.println("----------------");
        System.out.println("PRUEBA DEL CONSTRUCTOR");

        try {
            Producto p3 = new Producto("Mouse", -5, 3);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}