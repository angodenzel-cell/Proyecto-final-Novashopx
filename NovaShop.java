package com.mycompany.novashop;

import java.util.ArrayList;
import java.util.Scanner;

public class NovaShop {

    public static void main(String[] args) {

        ArrayList<Producto> productos = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("\n===== NOVASHOP =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Realizar venta");
            System.out.println("4. Buscar producto");
            System.out.println("5. Salir");

            try {

                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:

                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();

                        System.out.print("Stock: ");
                        int stock = sc.nextInt();

                        Producto producto =
                                new Producto(id, nombre, precio, stock);

                        productos.add(producto);

                        System.out.println("Producto registrado.");
                        break;

                    case 2:

                        System.out.println("\nLISTA DE PRODUCTOS");

                        for (Producto p : productos) {

                            System.out.println(
                                    p.getId()
                                    + " - "
                                    + p.getNombre()
                                    + " - $"
                                    + p.getPrecio()
                                    + " - Stock: "
                                    + p.getStock()
                            );
                        }

                        break;

                    case 3:

                        Pedido pedido = new Pedido();

                        pedido.realizarVenta();

                        break;

                    case 4:

                        sc.nextLine();

                        System.out.print("Nombre del producto: ");

                        String buscar = sc.nextLine();

                        boolean encontrado = false;

                        for (Producto p : productos) {

                            if (p.getNombre()
                                    .equalsIgnoreCase(buscar)) {

                                System.out.println(
                                        "Encontrado: "
                                        + p.getNombre()
                                        + " Precio: $"
                                        + p.getPrecio()
                                );

                                encontrado = true;
                            }
                        }

                        if (!encontrado) {

                            System.out.println(
                                    "Producto no encontrado"
                            );
                        }

                        break;

                    case 5:

                        System.out.println("Gracias por usar NovaShop");
                        break;

                    default:

                        System.out.println("Opción inválida");
                }

            } catch (Exception e) {

                System.out.println(
                        "Error: Ingrese datos válidos."
                );

                sc.nextLine();
            }

        }

    }
     }