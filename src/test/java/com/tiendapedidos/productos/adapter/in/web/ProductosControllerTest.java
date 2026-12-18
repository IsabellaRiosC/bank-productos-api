package com.tiendapedidos.productos.adapter.in.web;

import com.tiendapedidos.productos.adapter.in.web.mapper.ProductoApiMapper;
import com.tiendapedidos.productos.application.port.in.ConsultarProductosUseCase;
import com.tiendapedidos.productos.application.port.in.CrearProductoCommand;
import com.tiendapedidos.productos.application.port.in.CrearProductoUseCase;
import com.tiendapedidos.productos.domain.exception.ProductoNoEncontradoException;
import com.tiendapedidos.productos.domain.model.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductosController.class)
@Import({ProductoApiMapper.class, GlobalExceptionHandler.class})
class ProductosControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private CrearProductoUseCase crearProducto;

    @MockBean
    private ConsultarProductosUseCase consultarProductos;

    private static final String BODY_VALIDO = """
            {"id":"P004","nombre":"Monitor LG","precio":2500,"stock":15}
            """;

    @Test
    void post_valido_devuelve201ConLocation() throws Exception {
        Producto creado = new Producto("P004", "Monitor LG", null, 2500.0, 15);
        when(crearProducto.crear(any(CrearProductoCommand.class))).thenReturn(creado);

        mvc.perform(post("/api/v1/productos").contentType(MediaType.APPLICATION_JSON).content(BODY_VALIDO))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.endsWith("/api/v1/productos/P004")))
                .andExpect(jsonPath("$.producto.id").value("P004"));
    }

    @Test
    void post_conPrecioNegativo_devuelve400() throws Exception {
        String body = """
                {"id":"P004","nombre":"Monitor LG","precio":-5,"stock":15}
                """;
        mvc.perform(post("/api/v1/productos").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void get_inexistente_devuelve404() throws Exception {
        when(consultarProductos.obtenerPorId("nope")).thenThrow(new ProductoNoEncontradoException("nope"));

        mvc.perform(get("/api/v1/productos/nope"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }
}
