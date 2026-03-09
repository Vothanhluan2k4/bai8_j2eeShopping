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

    private Category createCategory(Category category) {
        return categoryRepository.save(category);
    }
    public Category delete(Interger id) {
        categoryRepository.deleteById(id);
    }
}
