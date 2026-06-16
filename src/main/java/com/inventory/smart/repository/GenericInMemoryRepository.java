package com.inventory.smart.repository;

import com.inventory.smart.exception.ResourceNotFoundException;
import com.inventory.smart.model.IIdentifiable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implementación abstracta en memoria usando estructuras thread-safe.
 * @param <T> Tipo de entidad que implemente IIdentifiable.
 * @author Juan
 * @since 1.0
 */
public abstract class GenericInMemoryRepository<T extends IIdentifiable> implements IGenericRepository<T, Long> {

    protected final ConcurrentHashMap<Long, T> dataStore = new ConcurrentHashMap<>();
    protected final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public List<T> findAll() {
        return new ArrayList<>(dataStore.values());
    }

    @Override
    public Optional<T> findById(Long id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(dataStore.get(id));
    }

    @Override
    public T save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula");
        }
        if (entity.getId() == null) {
            entity.setId(idGenerator.incrementAndGet());
        }
        dataStore.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        if (!dataStore.containsKey(id)) {
            throw new ResourceNotFoundException("No se encontró el recurso con ID: " + id);
        }
        dataStore.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return id != null && dataStore.containsKey(id);
    }

    @Override
    public long count() {
        return dataStore.size();
    }
}