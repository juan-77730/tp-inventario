package com.inventory.smart.exception;

/**
 * Excepción para violaciones de reglas de negocio (ej: borrar categoría con productos).
 * * @author Juan
 * @since 1.0
 */
public class BusinessRuleException extends RuntimeException {
    
    /**
     * Constructor con mensaje descriptivo.
     *
     * @param message Mensaje con la regla de negocio que se rompió.
     */
    public BusinessRuleException(String message) {
        super(message);
    }
}