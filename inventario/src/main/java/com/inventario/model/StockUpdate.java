package com.inventario.model;

import jakarta.validation.constraints.NotNull;

public class StockUpdate {

    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;

    public StockUpdate() {}

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
