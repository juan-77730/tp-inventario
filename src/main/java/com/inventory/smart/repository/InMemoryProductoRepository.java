package com.inventory.smart.repository;

import com.inventory.smart.model.Producto;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class InMemoryProductoRepository 
        extends GenericInMemoryRepository<Producto> 
        implements ProductoRepository {

    @Override
    public List<Producto> findByCategoria(Long categoriaId) {
        return dataStore.values().stream()
                .filter(p -> p.getCategoria() != null && p.getCategoria().getId().equals(categoriaId))
                .toList();
    }

    @Override
    public List<Producto> buscarPorNombre(String texto) {
        if (texto == null) return List.of();
        String lower = texto.toLowerCase();
        return dataStore.values().stream()
                .filter(p -> p.getNombre() != null && p.getNombre().toLowerCase().contains(lower))
                .toList();
    }
}