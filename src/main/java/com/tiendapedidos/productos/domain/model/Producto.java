package com.tiendapedidos.productos.domain.model;

public record Producto(
        String id,
        String nombre,
        String descripcion,
        Double precio,
        int stock) {
}
