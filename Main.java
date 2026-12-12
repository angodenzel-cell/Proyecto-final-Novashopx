package com.mycompany.novashop;

public class Main {

    public static void main(String[] args) {

        Producto p1 = new Producto(
                1,
                "Laptop",
                800,
                10
        );

        System.out.println("Producto: " + p1.getNombre());

        Pedido pedido = new Pedido();

        pedido.realizarVenta();
    }
}