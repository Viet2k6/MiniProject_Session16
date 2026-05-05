package com.example.session16.controller;

import com.example.session16.repository.OrderRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final OrderRepository repo;

    public AdminController(OrderRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("revenue", repo.totalRevenue());
        model.addAttribute("top", repo.topProducts(PageRequest.of(0,5)));

        return "dashboard";
    }
}
