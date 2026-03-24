package com.example.shopping.service;

import com.example.shopping.model.Category;
import com.example.shopping.model.Product;
import com.example.shopping.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.Comparator;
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

  public Page<Product> search(String key, String sort, Integer categoryId, Pageable pageable) {
    List<Product> result;

    if (key != null && !key.isBlank()) {
        result = productRepository.findByNameContainingIgnoreCase(key);
    } else {
        result = productRepository.findAll();
    }

    // Lọc theo category
    if (categoryId != null) {
        result = result.stream()
                .filter(p -> p.getCategory() != null
                          && p.getCategory().getId() == categoryId)
                .collect(java.util.stream.Collectors.toList());
    }

    // Sắp xếp theo giá
    if ("asc".equals(sort)) {
        result.sort(Comparator.comparing(Product::getPrice));
    } else if ("desc".equals(sort)) {
        result.sort(Comparator.comparing(Product::getPrice).reversed());
    }

    // Phân trang thủ công
    int start = (int) pageable.getOffset();
    int end = Math.min(start + pageable.getPageSize(), result.size());
    List<Product> pageContent = (start >= result.size()) ? List.of() : result.subList(start, end);

    return new PageImpl<>(pageContent, pageable, result.size());
}
}
