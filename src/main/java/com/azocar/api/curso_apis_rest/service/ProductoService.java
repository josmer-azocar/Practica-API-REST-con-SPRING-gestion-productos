package com.azocar.api.curso_apis_rest.service;

import com.azocar.api.curso_apis_rest.dto.ProductoDTO;
import com.azocar.api.curso_apis_rest.entity.EstadoProducto;
import com.azocar.api.curso_apis_rest.entity.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {

    ProductoDTO registrarProducto(Long categoriaId, ProductoDTO productoDTO);

    List<Producto> registrarListaProductos(List<Producto> producto);

    List<ProductoDTO> listarProductos();

    Optional<ProductoDTO> buscarPorNombre(String nombre);

    Optional<ProductoDTO> buscarPorId(Long idProducto);

    ProductoDTO actualizarProducto(Long idProducto, ProductoDTO productoDTO);

    void eliminarProducto(Long idProducto);

    ProductoDTO cambiarEstadoProducto(Long idProducto, EstadoProducto estadoProducto);

    List<ProductoDTO> obtenerProductosPorEstado(EstadoProducto estadoProducto);
}
