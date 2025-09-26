package com.azocar.api.curso_apis_rest.mapper;

import com.azocar.api.curso_apis_rest.dto.CategoriaDTO;
import com.azocar.api.curso_apis_rest.entity.Categoria;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    private ModelMapper modelMapper;

    public CategoriaMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public CategoriaDTO toDTO(Categoria categoria){
        return modelMapper.map(categoria, CategoriaDTO.class);
    }

    public Categoria toEntity(CategoriaDTO categoriaDTO){
        return modelMapper.map(categoriaDTO, Categoria.class);
    }
}
