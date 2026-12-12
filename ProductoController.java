package com.mycompany.novashop;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ProductoController {

    private final List<Producto> productos = new ArrayList<>();

    public ProductoController() {
        productos.add(new Producto(1, "Laptop", 800, 10));
        productos.add(new Producto(2, "Mouse", 25, 20));
        productos.add(new Producto(3, "Teclado", 45, 15));
    }

    // SERVICIO 1: MOSTRAR TODOS LOS PRODUCTOS
    @GetMapping("/productos")
    public synchronized List<Producto> obtenerProductos() {
        return new ArrayList<>(productos);
    }

    // SERVICIO 2: BUSCAR PRODUCTO POR ID
    @GetMapping("/productos/{id}")
    public synchronized Producto buscarProducto(@PathVariable int id) {

        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Producto no encontrado"
        );
    }

    // SERVICIO 3: REGISTRAR PRODUCTO
    @PostMapping("/productos")
    public synchronized Producto registrarProducto(
            @RequestBody Producto nuevoProducto) {

        validarProducto(nuevoProducto);

        for (Producto p : productos) {
            if (p.getId() == nuevoProducto.getId()) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Ya existe un producto con ese ID"
                );
            }
        }

        productos.add(nuevoProducto);
        return nuevoProducto;
    }

    // SERVICIO 4: ACTUALIZAR PRODUCTO
    @PutMapping("/productos/{id}")
    public synchronized Producto actualizarProducto(
            @PathVariable int id,
            @RequestBody Producto datosActualizados) {

        if (datosActualizados == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe enviar los datos del producto"
            );
        }

        for (Producto p : productos) {

            if (p.getId() == id) {

                if (datosActualizados.getNombre() == null
                        || datosActualizados.getNombre().isBlank()
                        || !Double.isFinite(datosActualizados.getPrecio())
                        || datosActualizados.getPrecio() <= 0
                        || datosActualizados.getStock() < 0) {

                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Los datos no son validos"
                    );
                }

                p.setNombre(datosActualizados.getNombre());
                p.setPrecio(datosActualizados.getPrecio());
                p.setStock(datosActualizados.getStock());

                return p;
            }
        }

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Producto no encontrado"
        );
    }

    // SERVICIO 5: ELIMINAR PRODUCTO
    @DeleteMapping("/productos/{id}")
    public synchronized String eliminarProducto(@PathVariable int id) {

        for (Producto p : productos) {

            if (p.getId() == id) {

                productos.remove(p);

                return "Producto eliminado correctamente";
            }
        }

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Producto no encontrado"
        );
    }

    // SERVICIO 8: CONSULTAR INVENTARIO
    @GetMapping("/inventario")
    public synchronized List<Producto> consultarInventario() {
        return new ArrayList<>(productos);
    }

    // VALIDAR DATOS DEL PRODUCTO
    private void validarProducto(Producto p) {

        if (p == null
                || p.getId() <= 0
                || p.getNombre() == null
                || p.getNombre().isBlank()
                || !Double.isFinite(p.getPrecio())
                || p.getPrecio() <= 0
                || p.getStock() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Datos del producto no validos"
            );
        }
    }
}