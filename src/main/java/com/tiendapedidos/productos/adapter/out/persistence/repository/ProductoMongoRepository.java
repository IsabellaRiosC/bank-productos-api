package com.tiendapedidos.productos.adapter.out.persistence.repository;

import com.tiendapedidos.productos.adapter.out.persistence.document.ProductoDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductoMongoRepository extends MongoRepository<ProductoDocument, String> {

}
