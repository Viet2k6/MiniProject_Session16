package com.example.session16.controller;

import com.example.session16.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/checkout")
    public String checkout(@SessionAttribute("cart") Map<Long, Integer> cart, String name) {

        service.checkout(cart, name);
        return "redirect:/";
    }
}
