package com.tiendapedidos.productos.adapter.out.persistence.mapper;

import com.tiendapedidos.productos.adapter.out.persistence.document.ProductoDocument;
import com.tiendapedidos.productos.domain.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoDocumentMapper {

    public ProductoDocument toDocument(Producto p) {
        return ProductoDocument.builder()
                .id(p.id())
                .nombre(p.nombre())
                .descripcion(p.descripcion())
                .precio(p.precio())
                .stock(p.stock())
                .build();
    }

    public Producto toDomain(ProductoDocument d) {
        return new Producto(
                d.getId(),
                d.getNombre(),
                d.getDescripcion(),
                d.getPrecio(),
                d.getStock());
    }
}
