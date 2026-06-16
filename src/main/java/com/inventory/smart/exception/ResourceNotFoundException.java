package com.inventory.smart.exception;

/**
 * Excepción lanzada cuando un recurso solicitado (Producto, Categoría) no existe.
 * * @author Juani
 * @since 1.0
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Constructor de la excepción con un mensaje detallado.
     *
     * @param message Mensaje que describe el error de búsqueda.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}