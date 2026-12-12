package com.mycompany.novashop;

public class Pedido implements IVenta {

    private int id;
    private int productoId;
    private String producto;
    private int cantidad;
    private double total;

    public Pedido() {
    }

    public Pedido(int id, int productoId, String producto,
                  int cantidad, double total) {

        this.id = id;
        this.productoId = productoId;
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public int getProductoId() {
        return productoId;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setProductoId(int productoId) {
        this.productoId = productoId;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public void realizarVenta() {
        System.out.println("Venta realizada correctamente");
    }
}