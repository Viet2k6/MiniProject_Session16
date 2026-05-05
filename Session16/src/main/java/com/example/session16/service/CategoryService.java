package com.example.session16.service;

import com.example.session16.model.Category;
import com.example.session16.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    public List<Category> findAll() {
        return repo.findAll();
    }

    public Category findById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void save(Category c) {
        repo.save(c);
    }

    public boolean delete(Long id) {
        Category c = repo.findById(id).orElseThrow();
        if (!c.getProducts().isEmpty()) return false;
        repo.delete(c);
        return true;
    }
}