package com.inventory.smart.model;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Entidad que representa un Producto del inventario con stock seguro para hilos.
 * * @author Juan
 * @since 1.0
 */
public class Producto implements IIdentifiable {
    private Long id;
    private String nombre;
    private String descripcion;
    private double precio;
    private final AtomicInteger stock = new AtomicInteger(0);
    private Categoria categoria; // Composición sobre herencia

    public Producto() {}

    @Override
    public Long getId() { return id; }
    @Override
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock.get(); }
    public void setStockInicial(int stockInicial) { this.stock.set(stockInicial); }

    /**
     * Incrementa el stock de forma atómica (thread-safe).
     * @param cantidad Unidades a ingresar.
     * @return El stock resultante.
     */
    public int incrementarStock(int cantidad) {
        return stock.addAndGet(cantidad);
    }

    /**
     * Decrementa el stock de forma atómica (thread-safe).
     * @param cantidad Unidades a retirar.
     * @return El stock resultante.
     */
    public int decrementarStock(int cantidad) {
        return stock.addAndGet(-cantidad);
    }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
