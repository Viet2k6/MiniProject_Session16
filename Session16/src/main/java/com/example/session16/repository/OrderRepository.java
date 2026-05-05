package com.example.session16.repository;

import com.example.session16.model.Order;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("""
SELECT p.name, SUM(d.quantity)
FROM OrderDetail d
JOIN d.product p
GROUP BY p.name
ORDER BY SUM(d.quantity) DESC
""")
    List<Object[]> topProducts(Pageable pageable);
    @Query("SELECT SUM(o.total) FROM Order o")
    Double totalRevenue();
}