package com.tiendapedidos.productos.adapter.in.web.mapper;

import com.tiendapedidos.productos.adapter.in.web.generated.model.PaginaProductos;
import com.tiendapedidos.productos.adapter.in.web.generated.model.ProductoRequest;
import com.tiendapedidos.productos.adapter.in.web.generated.model.ProductoResponse;
import com.tiendapedidos.productos.application.port.in.CrearProductoCommand;
import com.tiendapedidos.productos.domain.model.Pagina;
import com.tiendapedidos.productos.domain.model.Producto;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Component
public class ProductoApiMapper {

    public CrearProductoCommand toCommand(ProductoRequest request) {
        return new CrearProductoCommand(
                request.getId(),
                request.getNombre(),
                request.getDescripcion(),
                request.getPrecio(),
                request.getStock());
    }

    public ProductoResponse toResponse(Producto p) {
        return new ProductoResponse()
                .id(p.id())
                .nombre(p.nombre())
                .descripcion(p.descripcion())
                .precio(p.precio())
                .stock(p.stock());
    }

    public PaginaProductos toPagina(Pagina<Producto> pagina) {
        return new PaginaProductos()
                .content(pagina.contenido().stream().map(this::toResponse).toList())
                .page(pagina.pagina())
                .size(pagina.tamanio())
                .totalElements(pagina.totalElementos())
                .totalPages(pagina.totalPaginas());
    }
}
