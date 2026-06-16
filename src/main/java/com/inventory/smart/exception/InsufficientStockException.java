package com.inventory.smart.exception;

/**
 * Excepción lanzada cuando se intenta retirar más stock del disponible en un producto.
 * * @author Juan
 * @since 1.0
 */
public class InsufficientStockException extends RuntimeException {
    private final Long productoId;
    private final int stockDisponible;

    /**
     * Constructor detallado para la falta de stock.
     *
     * @param message Mensaje de error.
     * @param productoId ID del producto afectado.
     * @param stockDisponible El stock real que quedaba en el sistema.
     */
    public InsufficientStockException(String message, Long productoId, int stockDisponible) {
        super(message);
        this.productoId = productoId;
        this.stockDisponible = stockDisponible;
    }

    public Long getProductoId() { return productoId; }
    public int getStockDisponible() { return stockDisponible; }
}
