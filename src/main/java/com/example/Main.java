package com.example;

public class Main {
    public static void main(String[] args) {

        Product producto1 = new Product("P123", "Samsung", 1000.0, 50);
        Product producto2 = new Product("P124", "iPhone", 1500.0, 30);

        System.out.println("--- Estado Inicial ---");
        System.out.println(producto1.toString());
        System.out.println(producto2.toString());

        producto1.setPrice(8050.0); // Rebaja de precio
        producto2.setStock(28);     // Cambio en inventario

        System.out.println("\n--- Después de las modificaciones ---");
        System.out.println("Nuevo precio del producto 1 (" + producto1.getName() + "): $" + producto1.getPrice());
        System.out.println("Nuevo stock del producto 2 (" + producto2.getName() + "): " + producto2.getStock());

        System.out.println("\n--- Resumen Final ---");
        System.out.println(producto1);
        System.out.println(producto2);
    }
}