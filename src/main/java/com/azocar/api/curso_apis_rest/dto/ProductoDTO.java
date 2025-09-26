package com.azocar.api.curso_apis_rest.dto;

import com.azocar.api.curso_apis_rest.entity.Categoria;
import com.azocar.api.curso_apis_rest.entity.EstadoProducto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {

    private Long idProducto;

    @NotBlank(message = "El nombre del producto no puede estar vacío")
    @Size(max = 100, message = "El nombre del producto no debe exceder de los 100 caracteres")
    private String nombreProducto;

    @Size(max = 255, message = "La descripción del producto no debe exceder de los 255 caracteres")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 0, message = "El precio debe ser igual o mayor a 0")
    private Double precio;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0, message = "El precio debe ser al menos 1")
    private int cantidad;

    @NotNull(message = "El estado del producto es obligatorio")
    private EstadoProducto estado;

    private Categoria categoria;

}