package com.example.shopping.service;

import com.example.shopping.model.Category;
import com.example.shopping.model.Product;
import com.example.shopping.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Optional<Product> findById(int id) {
        return productRepository.findById(id);
    }

    public void deleteById(int id) {
        productRepository.deleteById(id);
    }

    public Product save(Product product) {
        Category candidate = product.getCategory();
        if (candidate != null) {
            categoryService.findById(candidate.getId())
                    .ifPresent(product::setCategory);
        }
        return productRepository.save(product);
    }
}
