package com.azocar.api.curso_apis_rest.service.impl;

import com.azocar.api.curso_apis_rest.dto.ProductoDTO;
import com.azocar.api.curso_apis_rest.entity.Categoria;
import com.azocar.api.curso_apis_rest.entity.EstadoProducto;
import com.azocar.api.curso_apis_rest.entity.Producto;
import com.azocar.api.curso_apis_rest.exceptions.BadRequestException;
import com.azocar.api.curso_apis_rest.exceptions.ResourceNotFoundException;
import com.azocar.api.curso_apis_rest.mapper.ProductoMapper;
import com.azocar.api.curso_apis_rest.repository.CategoriaRepository;
import com.azocar.api.curso_apis_rest.repository.ProductoRepository;
import com.azocar.api.curso_apis_rest.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private ProductoRepository productoRepository;
    private CategoriaRepository categoriaRepository;
    private ProductoMapper productoMapper;

    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.productoMapper = productoMapper;
    }

    @Override
    public ProductoDTO registrarProducto(Long categoriaId, ProductoDTO productoDTO) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria con ID" + categoriaId + " invalido"));

        if (productoDTO.getPrecio() == null || productoDTO.getPrecio() <= 0){
            throw new BadRequestException("El precio del producto debe ser mayor a 0");
        }

        Producto producto = productoMapper.toEntity(productoDTO);
        producto.setCategoria(categoria);

        Producto productoGuardado = productoRepository.save(producto);
        return productoMapper.toDTO(productoGuardado);
    }

    @Override
    public List<Producto> registrarListaProductos(List<Producto> productos) {
        return productoRepository.saveAll(productos);
    }

    @Override
    public List<ProductoDTO> listarProductos() {
       List<Producto> productos = productoRepository.findAll();
       return productos.stream()
               .map(productoMapper::toDTO)
               .toList();
    }

    @Override
    public Optional<ProductoDTO> buscarPorNombre(String nombre) {
        Optional<Producto> producto = productoRepository.findByNombreProducto(nombre);
        return producto.map(productoMapper::toDTO);
    }

    @Override
    public Optional<ProductoDTO> buscarPorId(Long idProducto) {
        Optional<Producto> producto = productoRepository.findById(idProducto);
        return producto.map(productoMapper::toDTO);
    }


    @Override
    public ProductoDTO actualizarProducto(Long idProducto, ProductoDTO productoDTO) {
        Producto productoExistente = productoRepository.findById(idProducto)
                .orElseThrow(()-> new ResourceNotFoundException("Producto con ID " + idProducto + " no encontrado"));

        productoExistente.setNombreProducto(productoDTO.getNombreProducto());
        productoExistente.setCantidad(productoDTO.getCantidad());
        productoExistente.setEstadoProducto(productoDTO.getEstado());
        productoExistente.setPrecio(productoDTO.getPrecio());
        productoExistente.setDescripcion(productoDTO.getDescripcion());

        if (productoDTO.getCategoria() != null && productoDTO.getCategoria().getIdCategoria() != null){
            Categoria categoria = categoriaRepository.findById(productoDTO.getCategoria().getIdCategoria())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoria invalida"));
            productoExistente.setCategoria(categoria);
        }

        Producto productoActualizado = productoRepository.save(productoExistente);
        return productoMapper.toDTO(productoActualizado);
    }

    @Override
    public void eliminarProducto(Long idProducto) {
        productoRepository.findById(idProducto)
                .orElseThrow(()-> new ResourceNotFoundException("Producto con ID " + idProducto + " no encontrado"));
        productoRepository.deleteById(idProducto);
    }

    @Override
    public ProductoDTO cambiarEstadoProducto(Long idProducto, EstadoProducto estadoProducto) {
        Producto productoExistente = productoRepository.findById(idProducto)
                .orElseThrow(()-> new ResourceNotFoundException("Producto con ID " + idProducto + " no encontrado"));
        productoExistente.setEstadoProducto(estadoProducto);

        Producto productoActualizado = productoRepository.save(productoExistente);
        return productoMapper.toDTO(productoActualizado);
    }

    @Override
    public List<ProductoDTO> obtenerProductosPorEstado(EstadoProducto estadoProducto) {
       List<Producto> productos = productoRepository.findByEstadoProducto(estadoProducto);
       return productos.stream()
               .map(productoMapper::toDTO)
               .toList();
    }
}
