package com.inventory.smart.model;

/**
 * Contrato para que todas las entidades del sistema tengan un ID numérico accesible.
 * * @author Juan
 * @since 1.0
 */
public interface IIdentifiable {
    /** @return El identificador único de la entidad */
    Long getId();
    /** @param id El nuevo identificador único */
    void setId(Long id);
}