package com.tiendapedidos.productos.application.service;

import com.tiendapedidos.productos.application.port.in.ConsultarProductosUseCase;
import com.tiendapedidos.productos.application.port.in.CrearProductoCommand;
import com.tiendapedidos.productos.application.port.in.CrearProductoUseCase;
import com.tiendapedidos.productos.application.port.out.ProductoRepositoryPort;
import com.tiendapedidos.productos.domain.exception.ProductoDuplicadoException;
import com.tiendapedidos.productos.domain.exception.ProductoNoEncontradoException;
import com.tiendapedidos.productos.domain.model.Pagina;
import com.tiendapedidos.productos.domain.model.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Service
public class ProductoService implements CrearProductoUseCase, ConsultarProductosUseCase {

    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    private final ProductoRepositoryPort repositorio;

    public ProductoService(ProductoRepositoryPort repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Producto crear(CrearProductoCommand cmd) {
        Producto nuevo = new Producto(
                cmd.id(),
                cmd.nombre(),
                cmd.descripcion(),
                cmd.precio(),
                cmd.stock());

        Producto guardado = repositorio.guardar(nuevo);
        log.info("Producto creado id={} nombre={}", guardado.id(), guardado.nombre());
        return guardado;
    }

    @Override
    public Pagina<Producto> listar(int pagina, int tamanio) {
        return repositorio.buscarTodos(pagina, tamanio);
    }

    @Override
    public Producto obtenerPorId(String id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new ProductoNoEncontradoException(id));
    }
}
