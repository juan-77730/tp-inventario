package com.inventory.smart.dto;

public record AlertaStockResponse(
    Long productoId,
    String productoNombre,
    int stockActual,
    String nivelAlerta // BAJO o CRITICO
) {}
