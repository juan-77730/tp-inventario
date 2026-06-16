package com.inventory.smart.repository;

import com.inventory.smart.model.Categoria;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryCategoriaRepository 
        extends GenericInMemoryRepository<Categoria> 
        implements CategoriaRepository {
    // Hereda todo el comportamiento base sin necesidad de queries extra
}