package com.tiendapedidos.productos.application.port.in;

import com.tiendapedidos.productos.domain.model.Producto;

public interface CrearProductoUseCase {

    Producto crear(CrearProductoCommand comando);
}
