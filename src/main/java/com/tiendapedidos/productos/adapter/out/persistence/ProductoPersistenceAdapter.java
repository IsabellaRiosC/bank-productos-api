package com.tiendapedidos.productos.adapter.out.persistence;

import com.tiendapedidos.productos.adapter.out.persistence.document.ProductoDocument;
import com.tiendapedidos.productos.adapter.out.persistence.mapper.ProductoDocumentMapper;
import com.tiendapedidos.productos.adapter.out.persistence.repository.ProductoMongoRepository;
import com.tiendapedidos.productos.application.port.out.ProductoRepositoryPort;
import com.tiendapedidos.productos.domain.exception.ProductoDuplicadoException;
import com.tiendapedidos.productos.domain.model.Pagina;
import com.tiendapedidos.productos.domain.model.Producto;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ProductoPersistenceAdapter implements ProductoRepositoryPort {

    private final ProductoMongoRepository repository;
    private final ProductoDocumentMapper mapper;

    public ProductoPersistenceAdapter(ProductoMongoRepository repository, ProductoDocumentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Producto guardar(Producto producto) {
        try {
            // insert (no save): si el id ya existe lanza DuplicateKeyException y se responde 409 en lugar de sobrescribir.
            ProductoDocument guardado = repository.insert(mapper.toDocument(producto));
            return mapper.toDomain(guardado);
        } catch (DuplicateKeyException ex) {
            throw new ProductoDuplicadoException(producto.id());
        }
    }

    @Override
    public Optional<Producto> buscarPorId(String id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Pagina<Producto> buscarTodos(int pagina, int tamanio) {
        // Se ordena por id (_id): en Cosmos DB es el único campo indexado siempre; ordenar por otro campo exige crear su índice.
        PageRequest pageable = PageRequest.of(pagina, tamanio, Sort.by(Sort.Direction.ASC, "id"));
        Page<ProductoDocument> resultado = repository.findAll(pageable);
        return new Pagina<>(
                resultado.getContent().stream().map(mapper::toDomain).toList(),
                resultado.getNumber(),
                resultado.getSize(),
                resultado.getTotalElements(),
                resultado.getTotalPages());
    }
}
