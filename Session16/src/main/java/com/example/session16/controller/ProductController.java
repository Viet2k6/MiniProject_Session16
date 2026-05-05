package com.example.session16.controller;

import com.example.session16.service.ProductService;
import com.example.session16.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductController(ProductService productService,
                             CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {

        var result = productService.search(name, min, max, categoryId, page);

        model.addAttribute("list", result.getContent());
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("categories", categoryService.findAll());


        model.addAttribute("name", name);
        model.addAttribute("min", min);
        model.addAttribute("max", max);
        model.addAttribute("categoryId", categoryId);

        return "product-list";
    }
}
