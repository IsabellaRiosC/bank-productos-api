package com.tiendapedidos.productos.application.service;

import com.tiendapedidos.productos.application.port.in.CrearProductoCommand;
import com.tiendapedidos.productos.application.port.out.ProductoRepositoryPort;
import com.tiendapedidos.productos.domain.exception.ProductoDuplicadoException;
import com.tiendapedidos.productos.domain.exception.ProductoNoEncontradoException;
import com.tiendapedidos.productos.domain.model.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    private static final Instant AHORA = Instant.parse("2026-01-01T00:00:00Z");

    @Mock
    private ProductoRepositoryPort repositorio;

    private ProductoService servicio;

    @BeforeEach
    void setUp() {
        servicio = new ProductoService(repositorio);
    }

    private CrearProductoCommand comando() {
        return new CrearProductoCommand("P004", "Monitor LG", "QHD", 2500.0, 15);
    }

    @Test
    void crear_guardaProductoCorrectamente() {
        when(repositorio.guardar(any(Producto.class))).thenAnswer(inv -> inv.getArgument(0));

        Producto creado = servicio.crear(comando());

        assertEquals("P004", creado.id());
        assertEquals("Monitor LG", creado.nombre());
        verify(repositorio).guardar(any(Producto.class));
    }

    @Test
    void crear_conIdExistente_lanzaDuplicado() {
        when(repositorio.guardar(any(Producto.class)))
                .thenThrow(new ProductoDuplicadoException("P004"));

        assertThrows(ProductoDuplicadoException.class, () -> servicio.crear(comando()));
        verify(repositorio).guardar(any());
    }

    @Test
    void obtenerPorId_inexistente_lanzaNoEncontrado() {
        when(repositorio.buscarPorId("x")).thenReturn(Optional.empty());

        assertThrows(ProductoNoEncontradoException.class, () -> servicio.obtenerPorId("x"));
    }
}
