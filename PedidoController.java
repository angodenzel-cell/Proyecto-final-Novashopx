package com.mycompany.novashop;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class PedidoController {

    private final List<Pedido> pedidos = new ArrayList<>();

    public PedidoController() {

        pedidos.add(
            new Pedido(1, 1, "Laptop", 2, 1600)
        );

        pedidos.add(
            new Pedido(2, 3, "Teclado", 3, 135)
        );
    }

    // SERVICIO 6: CONSULTAR PEDIDOS
    @GetMapping("/pedidos")
    public synchronized List<Pedido> obtenerPedidos() {

        return new ArrayList<>(pedidos);
    }

    // SERVICIO 7: REGISTRAR PEDIDO
    @PostMapping("/pedidos")
    public synchronized Pedido registrarPedido(
            @RequestBody Pedido nuevoPedido) {

        if (nuevoPedido == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe enviar la informacion del pedido");
        }

        if (nuevoPedido.getCantidad() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La cantidad debe ser mayor que cero");
        }

        int nuevoId = pedidos.size() + 1;

        nuevoPedido.setId(nuevoId);

        pedidos.add(nuevoPedido);

        return nuevoPedido;
    }
}