package com.tiendapedidos.productos.adapter.in.web.generated.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.tiendapedidos.productos.adapter.in.web.generated.model.ProductoResponse;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CrearProductoResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.8.0")
public class CrearProductoResponse {

  private String mensaje;

  private ProductoResponse producto;

  public CrearProductoResponse mensaje(String mensaje) {
    this.mensaje = mensaje;
    return this;
  }

  /**
   * Get mensaje
   * @return mensaje
   */
  
  @JsonProperty("mensaje")
  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  public CrearProductoResponse producto(ProductoResponse producto) {
    this.producto = producto;
    return this;
  }

  /**
   * Get producto
   * @return producto
   */
  @Valid 
  @JsonProperty("producto")
  public ProductoResponse getProducto() {
    return producto;
  }

  public void setProducto(ProductoResponse producto) {
    this.producto = producto;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CrearProductoResponse crearProductoResponse = (CrearProductoResponse) o;
    return Objects.equals(this.mensaje, crearProductoResponse.mensaje) &&
        Objects.equals(this.producto, crearProductoResponse.producto);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mensaje, producto);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CrearProductoResponse {\n");
    sb.append("    mensaje: ").append(toIndentedString(mensaje)).append("\n");
    sb.append("    producto: ").append(toIndentedString(producto)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}


