package com.example.session16.service;

import com.example.session16.model.*;
import com.example.session16.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    @Transactional
    public void checkout(Map<Long, Integer> cart, String name) {

        Order order = new Order();
        order.setCustomerName(name);

        List<OrderDetail> details = new ArrayList<>();
        double total = 0;

        for (Map.Entry<Long, Integer> e : cart.entrySet()) {

            Product p = productRepo.findById(e.getKey()).orElseThrow();

            if (p.getStock() < e.getValue()) {
                throw new RuntimeException("Không đủ hàng: " + p.getName());
            }

            p.setStock(p.getStock() - e.getValue());

            OrderDetail d = new OrderDetail();
            d.setProduct(p);
            d.setQuantity(e.getValue());
            d.setOrder(order);

            details.add(d);
            total += p.getPrice() * e.getValue();
        }

        order.setDetails(details);
        order.setTotal(total);

        orderRepo.save(order);
    }
}
