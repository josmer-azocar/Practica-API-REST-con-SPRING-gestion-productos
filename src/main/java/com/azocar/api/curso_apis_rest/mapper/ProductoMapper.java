package com.azocar.api.curso_apis_rest.mapper;

import com.azocar.api.curso_apis_rest.dto.ProductoDTO;
import com.azocar.api.curso_apis_rest.entity.Producto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    private ModelMapper modelMapper;

    public ProductoMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Producto toEntity(ProductoDTO productoDTO){
        return modelMapper.map(productoDTO, Producto.class);
    }

    public void toEntity(ProductoDTO productoDTO, Producto productoExistente){
        modelMapper.map(productoDTO, productoExistente);
    }

    public ProductoDTO toDTO(Producto producto){
        return modelMapper.map(producto, ProductoDTO.class);
    }
}
