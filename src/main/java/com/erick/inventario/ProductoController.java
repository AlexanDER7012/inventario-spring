package com.erick.inventario;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    record Producto(Long id, String nombre, double precio) {}

    private final Map<Long, Producto> productos = Map.of(
            1L, new Producto(1L, "Teclado", 150.0),
            2L, new Producto(2L, "Mouse", 80.0)
    );

    @GetMapping("/{id}")
    public Producto ver(@PathVariable Long id) {
        Producto producto = productos.get(id);
        if (producto == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no existe");
        }
        return producto;
    }
}