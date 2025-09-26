package com.azocar.api.curso_apis_rest.controller;

import com.azocar.api.curso_apis_rest.dto.CategoriaDTO;
import com.azocar.api.curso_apis_rest.exceptions.ResourceNotFoundException;
import com.azocar.api.curso_apis_rest.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> crearCategoria(@Valid @RequestBody CategoriaDTO categoriaDTO){
        CategoriaDTO nuevaCategoria = categoriaService.crearCategoria(categoriaDTO);
        return new ResponseEntity<>(nuevaCategoria, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> listarCategorias(){
        List<CategoriaDTO> categorias = categoriaService.listarCategoria();
        return new ResponseEntity<>(categorias, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> obtenerCategoriaPorId(@PathVariable Long id) {
        Optional<CategoriaDTO> categoriaOptional = categoriaService.obtenerCategoriaPorId(id);
        if(categoriaOptional.isPresent()){
            return new ResponseEntity<>(categoriaOptional.get(), HttpStatus.OK);
        }
        else {
            throw new ResourceNotFoundException("Categoria no encontrada");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizarCategoria(@PathVariable Long id, @RequestBody CategoriaDTO categoriaDTO){
        try{
            CategoriaDTO categoriaActualizada = categoriaService.actualizarCategoria(id, categoriaDTO);
            if (categoriaActualizada != null){
                return new ResponseEntity<>(categoriaActualizada, HttpStatus.OK);
            } else{
                throw new ResourceNotFoundException("Categoria no encontrada para actualizar");
            }
        }catch (Exception exc){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id){
        try{
            categoriaService.eliminarCategoria(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }catch (Exception exc){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
