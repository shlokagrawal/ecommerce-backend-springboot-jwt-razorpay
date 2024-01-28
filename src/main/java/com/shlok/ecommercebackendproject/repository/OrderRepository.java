package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByUser_Id(Long userId); // This is not similar with sir's code.

    // sir's equivalent code is below. But I don't think we will need different queries for different orderStatus.
//    @Query("SELECT o FROM Order o WHERE o.user.id = :userId AND (o.orderStatus = PLACED OR o.orderStatus = CONFIRMED OR o.orderStatus = SHIPPED OR o.orderStatus = DELIVERED)")
//    public List<Order> getUsersOrders(@Param("userId") Long userId);
}