package com.bakery.service;


import com.bakery.entities.Product;
import com.bakery.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


import java.util.List;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductRepository repository;

    public List<Product> listAll() {
        return repository.listAll();
    }

    public void addProduct(Product product) {
        repository.persist(product);
    }

    public void updateProduct(Product product) {
        repository.persist(product);
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }


}
