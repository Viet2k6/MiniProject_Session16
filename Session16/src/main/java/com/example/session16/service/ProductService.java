package com.example.session16.service;

import com.example.session16.model.Product;
import com.example.session16.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Page<Product> search(String name, Double min, Double max, Long categoryId, int page) {
        Specification<Product> spec = (root, query, cb) -> {
            var p = cb.conjunction();
            if (name != null && !name.isEmpty())
                p = cb.and(p, cb.like(root.get("name"), "%" + name + "%"));
            if (min != null)
                p = cb.and(p, cb.ge(root.get("price"), min));
            if (max != null)
                p = cb.and(p, cb.le(root.get("price"), max));
            if (categoryId != null)
                p = cb.and(p, cb.equal(root.get("category").get("id"), categoryId));

            return p;
        };

        return repo.findAll(spec, PageRequest.of(page, 5));
    }

    public void save(Product p) {
        repo.save(p);
    }

    public Product findById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
