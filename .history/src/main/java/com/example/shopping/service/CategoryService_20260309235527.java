package com.example.shopping.service;

import com.example.shopping.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class CategoryService {
    @Authowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(int id) {
        return categoryRepository.findById(id).orElse(null);
    }

    private Category createCategory(String name) {
        int id = idSequence.incrementAndGet();
        return new Category(id, name);
    }
    public Category delete(Category category) {
        categoryRepository.deleteById(category.getId());
        return category;
    }
}
