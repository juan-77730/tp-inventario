package com.inventory.smart.repository;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz genérica para operaciones CRUD básicas.
 * @param <T> Tipo de la entidad.
 * @param <ID> Tipo del identificador.
 * @author Juan
 * @since 1.0
 */
public interface IGenericRepository<T, ID> {
    List<T> findAll();
    Optional<T> findById(ID id);
    T save(T entity);
    void deleteById(ID id);
    boolean existsById(ID id);
    long count();
}