package com.tiendapedidos.productos.adapter.in.web;

import com.tiendapedidos.productos.adapter.in.web.generated.api.ProductosApi;
import com.tiendapedidos.productos.adapter.in.web.generated.model.CrearProductoResponse;
import com.tiendapedidos.productos.adapter.in.web.generated.model.PaginaProductos;
import com.tiendapedidos.productos.adapter.in.web.generated.model.ProductoRequest;
import com.tiendapedidos.productos.adapter.in.web.generated.model.ProductoResponse;
import com.tiendapedidos.productos.adapter.in.web.mapper.ProductoApiMapper;
import com.tiendapedidos.productos.application.port.in.ConsultarProductosUseCase;
import com.tiendapedidos.productos.application.port.in.CrearProductoUseCase;
import com.tiendapedidos.productos.domain.model.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

/** Implementa la interfaz generada desde el contrato OpenAPI. */
@RestController
public class ProductosController implements ProductosApi {

    private final CrearProductoUseCase crearProducto;
    private final ConsultarProductosUseCase consultarProductos;
    private final ProductoApiMapper mapper;

    public ProductosController(CrearProductoUseCase crearProducto,
                               ConsultarProductosUseCase consultarProductos,
                               ProductoApiMapper mapper) {
        this.crearProducto = crearProducto;
        this.consultarProductos = consultarProductos;
        this.mapper = mapper;
    }

    @Override
    public ResponseEntity<PaginaProductos> listarProductos(Integer page, Integer size) {
        return ResponseEntity.ok(mapper.toPagina(consultarProductos.listar(page, size)));
    }

    @Override
    public ResponseEntity<ProductoResponse> obtenerProductoPorId(String id) {
        return ResponseEntity.ok(mapper.toResponse(consultarProductos.obtenerPorId(id)));
    }

    @Override
    public ResponseEntity<CrearProductoResponse> crearProducto(ProductoRequest productoRequest) {
        Producto creado = crearProducto.crear(mapper.toCommand(productoRequest));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creado.id())
                .toUri();
        CrearProductoResponse response = new CrearProductoResponse()
                .mensaje("Se guardó correctamente el nuevo producto")
                .producto(mapper.toResponse(creado));
        return ResponseEntity.created(location).body(response);
    }
}
