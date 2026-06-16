package com.inventory.smart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MovimientoRequest(
    @NotNull(message = "El ID del producto es obligatorio")
    Long productoId,

    @NotBlank(message = "El tipo de movimiento (ENTRADA o SALIDA) es obligatorio")
    String tipo,

    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    int cantidad,

    @NotBlank(message = "El motivo del movimiento es obligatorio")
    String motivo
) {}
