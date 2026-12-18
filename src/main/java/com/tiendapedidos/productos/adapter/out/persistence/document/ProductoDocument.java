package com.tiendapedidos.productos.adapter.out.persistence.document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/** Documento de la colección "Productos" en la base Tiendapedidos. */
@Document(collection = "Productos")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDocument {

    @Id
    private String id;

    private String nombre;
    private String descripcion;

    private Double precio;

    private int stock;
}
