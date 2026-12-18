package com.tiendapedidos.productos.application.port.in;

import com.tiendapedidos.productos.domain.model.Pagina;
import com.tiendapedidos.productos.domain.model.Producto;

public interface ConsultarProductosUseCase {

    Pagina<Producto> listar(int pagina, int tamanio);

    Producto obtenerPorId(String id);
}
