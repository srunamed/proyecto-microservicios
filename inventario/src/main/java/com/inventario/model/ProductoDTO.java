package com.inventario.model;

import jakarta.validation.constraints.*;
import lombok.*;

public class ProductoDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        @NotBlank(message = "El nombre es obligatorio")
        private String nombre;

        private String descripcion;

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
        private Double precio;

        @NotNull(message = "El stock es obligatorio")
        @Min(value = 0, message = "El stock no puede ser negativo")
        private Integer stock;

        @NotBlank(message = "La categoría es obligatoria")
        private String categoria;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String nombre;
        private String descripcion;
        private Double precio;
        private Integer stock;
        private String categoria;
        private String createdAt;
        private String updatedAt;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StockUpdate {
        @NotNull(message = "La cantidad es obligatoria")
        private Integer cantidad;
    }
}
