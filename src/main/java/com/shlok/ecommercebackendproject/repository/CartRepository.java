package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUser_Id(Long userId);
    // this is not similar with sir's code.
}