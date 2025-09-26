package com.azocar.api.curso_apis_rest.service;

import com.azocar.api.curso_apis_rest.dto.CategoriaDTO;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    CategoriaDTO crearCategoria(CategoriaDTO categoriaDTO);

    List<CategoriaDTO> listarCategoria();

    Optional<CategoriaDTO> obtenerCategoriaPorId(Long idCategoria);

    CategoriaDTO actualizarCategoria(Long idCategoria, CategoriaDTO categoriaDTO);

    void eliminarCategoria(Long idCategoria);
}
