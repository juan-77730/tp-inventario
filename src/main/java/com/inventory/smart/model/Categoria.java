package com.inventory.smart.model;

/**
 * Entidad que representa una Categoría de productos.
 * * @author Juan
 * @since 1.0
 */
public class Categoria implements IIdentifiable {
    private Long id;
    private String nombre;

    public Categoria() {}

    public Categoria(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public Long getId() { return id; }
    @Override
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}