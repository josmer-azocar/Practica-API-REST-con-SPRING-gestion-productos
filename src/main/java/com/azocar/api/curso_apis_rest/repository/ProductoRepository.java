package com.azocar.api.curso_apis_rest.repository;

import com.azocar.api.curso_apis_rest.entity.EstadoProducto;
import com.azocar.api.curso_apis_rest.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByNombreProducto(String nombreProducto);

    Optional<Producto> findById(Long idProducto);

    List<Producto> findByEstadoProducto(EstadoProducto estadoProducto);
}
