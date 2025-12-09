package com.hackerrank.productapi.repository;

import com.hackerrank.productapi.model.Product;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class ProductRepository {

    private final Map<Long, Product> products = new HashMap<>();

    public ProductRepository() {
        products.put(1L, new Product(1L, "Laptop Lenovo", "Laptop con procesador i7 y 16GB RAM", 3200.0, "https://example.com/laptop.jpg"));
        products.put(2L, new Product(2L, "Smartphone Samsung", "Pantalla AMOLED de 6.5 pulgadas", 1800.0, "https://example.com/samsung.jpg"));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }
}
