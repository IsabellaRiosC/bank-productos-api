package com.tiendapedidos.productos.application.port.in;

public record CrearProductoCommand(
        String id,
        String nombre,
        String descripcion,
        Double precio,
        int stock) {
}
