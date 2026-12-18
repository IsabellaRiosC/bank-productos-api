package com.tiendapedidos.productos.application.port.out;

import com.tiendapedidos.productos.domain.model.Pagina;
import com.tiendapedidos.productos.domain.model.Producto;

import java.util.Optional;

public interface ProductoRepositoryPort {

    Producto guardar(Producto producto);

    Optional<Producto> buscarPorId(String id);

    Pagina<Producto> buscarTodos(int pagina, int tamanio);
}
