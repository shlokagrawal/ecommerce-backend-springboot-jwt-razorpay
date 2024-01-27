package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}