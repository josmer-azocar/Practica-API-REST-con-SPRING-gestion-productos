package com.azocar.api.curso_apis_rest.controller;

import com.azocar.api.curso_apis_rest.dto.ProductoDTO;
import com.azocar.api.curso_apis_rest.entity.EstadoProducto;
import com.azocar.api.curso_apis_rest.entity.Producto;
import com.azocar.api.curso_apis_rest.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("/registrar/{categoriaId}")
    public ResponseEntity<?> registrarProducto(
            @PathVariable Long categoriaId,
            @RequestParam(value = "nombreProducto", required = true) String nombreProducto,
            @RequestParam("descripcion") String descripcion,
            @RequestParam("precio") Double precio,
            @RequestParam("cantidad") int cantidad,
            @RequestParam("estado") EstadoProducto estado

    ) {
        ProductoDTO productoDTO = new ProductoDTO();
        productoDTO.setNombreProducto(nombreProducto);
        productoDTO.setDescripcion(descripcion);
        productoDTO.setPrecio(precio);
        productoDTO.setCantidad(cantidad);
        productoDTO.setEstado(estado);

        ProductoDTO productoBBDD = productoService.registrarProducto(categoriaId, productoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoBBDD);
    }

    @PostMapping("/registrar_lista")
    public ResponseEntity<List<Producto>> registrarProductos(@RequestBody List<Producto> productos) {
        List<Producto> listaProductos = productoService.registrarListaProductos(productos);
        return ResponseEntity.status(HttpStatus.CREATED).body(listaProductos);
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listarProductos() {
        List<ProductoDTO> productos = productoService.listarProductos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
        Optional<ProductoDTO> productoDTO = productoService.buscarPorNombre(nombre);
        return productoDTO.isPresent() ? ResponseEntity.ok(productoDTO.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto no encontrado");
    }

    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<ProductoDTO> productoDTO = productoService.buscarPorId(id);
        return productoDTO.isPresent() ? ResponseEntity.ok(productoDTO.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto no encontrado");
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Long id,
                                                @RequestParam("nombreProducto") String nombreProducto,
                                                @RequestParam("descripcion") String descripcion,
                                                @RequestParam("precio") Double precio,
                                                @RequestParam("cantidad") int cantidad,
                                                @RequestParam("estado") EstadoProducto estado) {
        try {
            ProductoDTO productoDTO = new ProductoDTO();
            productoDTO.setNombreProducto(nombreProducto);
            productoDTO.setDescripcion(descripcion);
            productoDTO.setPrecio(precio);
            productoDTO.setCantidad(cantidad);
            productoDTO.setEstado(estado);


            ProductoDTO productoActualizado = productoService.actualizarProducto(id, productoDTO);
            return ResponseEntity.ok(productoActualizado);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        try {
            productoService.eliminarProducto(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception exc) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exc.getMessage());
        }
    }

    @PutMapping("/estado/{id}")
    public ResponseEntity<?> cambiarEstadoProducto(@PathVariable Long id, @RequestBody EstadoProducto estadoProducto) {
        try {
            ProductoDTO productoActualizado = productoService.cambiarEstadoProducto(id, estadoProducto);
            return ResponseEntity.ok(productoActualizado);
        } catch (Exception exc) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exc.getMessage());
        }
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ProductoDTO>> listarProductosPorEstado(@PathVariable EstadoProducto estado) {
        List<ProductoDTO> productos = productoService.obtenerProductosPorEstado(estado);
        return ResponseEntity.ok(productos);
    }
}
