package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.OrderException;
import com.shlok.ecommercebackendproject.model.Address;
import com.shlok.ecommercebackendproject.model.Order;
import com.shlok.ecommercebackendproject.model.User;

import java.util.List;

public interface OrderService {
	
	public Order createOrder(User user, Address shippingAddress);
	
	public Order findOrderById(Long orderId) throws OrderException;
	
	public List<Order> usersOrderHistory(Long userId) throws OrderException;
	
	public Order placedOrder(Long orderId) throws OrderException;
	
	public Order confirmedOrder(Long orderId)throws OrderException;
	
	public Order shippedOrder(Long orderId) throws OrderException;
	
	public Order deliveredOrder(Long orderId) throws OrderException;
	
	public Order cancelledOrder(Long orderId) throws OrderException;
	
	public List<Order> getAllOrders();
	
	public void deleteOrder(Long orderId) throws OrderException;
	
}