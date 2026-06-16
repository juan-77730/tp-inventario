package com.inventory.smart.dto;

import java.time.LocalDateTime;

public record MovimientoResponse(
    Long id,
    Long productoId,
    String tipo,
    int cantidad,
    int stockResultante,
    String motivo,
    LocalDateTime fecha
) {}