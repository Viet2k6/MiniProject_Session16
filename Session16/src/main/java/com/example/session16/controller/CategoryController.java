package com.example.session16.controller;

import com.example.session16.model.Category;
import com.example.session16.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.findAll());
        model.addAttribute("category", new Category());
        return "category-list";
    }

    @PostMapping("/save")
    public String save(Category c) {
        service.save(c);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("category", service.findById(id));
        model.addAttribute("list", service.findAll());
        return "category-list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        if (!service.delete(id)) {
            ra.addFlashAttribute("error", "Không thể xóa vì có sản phẩm");
        }
        return "redirect:/categories";
    }
}
