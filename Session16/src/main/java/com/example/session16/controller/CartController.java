package com.example.session16.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.*;

@Controller
@RequestMapping("/cart")
@SessionAttributes("cart")
public class CartController {

    @ModelAttribute("cart")
    public Map<Long, Integer> cart() {
        return new HashMap<>();
    }

    @PostMapping("/add")
    public String add(Long id, @ModelAttribute("cart") Map<Long, Integer> cart) {
        cart.put(id, cart.getOrDefault(id, 0) + 1);
        return "redirect:/";
    }

    @GetMapping
    public String view() {
        return "cart";
    }

    @PostMapping("/clear")
    public String clear(SessionStatus status) {
        status.setComplete();
        return "redirect:/cart";
    }
}
