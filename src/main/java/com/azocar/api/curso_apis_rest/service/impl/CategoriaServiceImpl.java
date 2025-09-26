package com.azocar.api.curso_apis_rest.service.impl;

import com.azocar.api.curso_apis_rest.dto.CategoriaDTO;
import com.azocar.api.curso_apis_rest.entity.Categoria;
import com.azocar.api.curso_apis_rest.exceptions.BadRequestException;
import com.azocar.api.curso_apis_rest.exceptions.ResourceNotFoundException;
import com.azocar.api.curso_apis_rest.mapper.CategoriaMapper;
import com.azocar.api.curso_apis_rest.repository.CategoriaRepository;
import com.azocar.api.curso_apis_rest.service.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private CategoriaRepository categoriaRepository;

    private CategoriaMapper categoriaMapper;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository, CategoriaMapper categoriaMapper) {
        this.categoriaRepository = categoriaRepository;
        this.categoriaMapper = categoriaMapper;
    }

    @Override
    public CategoriaDTO crearCategoria(CategoriaDTO categoriaDTO) {
        if (categoriaRepository.existsByNombreCategoria(categoriaDTO.getNombreCategoria())){
            throw new BadRequestException("Ya existe esa categoria");
        }
        Categoria categoria = categoriaMapper.toEntity(categoriaDTO);
        Categoria nuevaCategoria = categoriaRepository.save(categoria);
        return categoriaMapper.toDTO(nuevaCategoria);
    }

    @Override
    public List<CategoriaDTO> listarCategoria() {
        List<Categoria> categorias = categoriaRepository.findAll();
        return categorias.stream()
                .map(categoriaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CategoriaDTO> obtenerCategoriaPorId(Long idCategoria) {
       Optional<Categoria> categoria = categoriaRepository.findById(idCategoria);
       return categoria.map(categoriaMapper::toDTO);
    }

    @Override
    public CategoriaDTO actualizarCategoria(Long idCategoria, CategoriaDTO categoriaDTO) {
        Categoria categoriaExistente = categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        categoriaExistente.setNombreCategoria(categoriaDTO.getNombreCategoria());
        Categoria categoriaActualizada = categoriaRepository.save(categoriaExistente);
        return categoriaMapper.toDTO(categoriaActualizada);
    }

    @Override
    public void eliminarCategoria(Long idCategoria) {
        Optional<Categoria> categoriaExistente = categoriaRepository.findById(idCategoria);
        if(!categoriaExistente.isPresent()){
            throw new ResourceNotFoundException("Categoria no encontrada para eliminar");
        }
        categoriaRepository.deleteById(idCategoria);
    }
}
