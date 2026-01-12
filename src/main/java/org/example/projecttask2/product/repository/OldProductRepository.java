package org.example.projecttask2.product.repository;

import org.springframework.stereotype.Repository;
import org.example.projecttask2.product.domain.Product;

import java.util.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OldProductRepository {

    protected final Map<Long, Product> map = new HashMap<>();
    protected Long counter = 1L;

    public Product save(Product entity) {
        setId(entity);
        return entity;
    }

    private Product setId(Product entity) {
        if (entity.getId() != null) {
            map.put(entity.getId(), entity);
            return entity;
        }
        entity.setId(counter);
        map.put(counter, entity);
        counter++;
        return entity;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(map.values());
    }

    public void deleteById(Long id) {
        map.remove(id);
    }
}

