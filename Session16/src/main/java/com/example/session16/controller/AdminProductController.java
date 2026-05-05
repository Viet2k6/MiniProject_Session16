package com.example.session16.controller;

import com.example.session16.model.Product;
import com.example.session16.service.CategoryService;
import com.example.session16.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private final ProductService service;
    private final CategoryService categoryService;

    public AdminProductController(ProductService service, CategoryService categoryService) {
        this.service = service;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("list", service.search(null,null,null,null,0).getContent());
        return "product-admin";
    }

    @PostMapping("/save")
    public String save(Product p) {
        service.save(p);
        return "redirect:/admin/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("product", service.findById(id));
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("list", service.search(null,null,null,null,0).getContent());
        return "product-admin";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/products";
    }
}