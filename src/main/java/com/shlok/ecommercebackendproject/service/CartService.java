package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.CartItemException;
import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.Cart;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.request.AddItemRequest;

public interface CartService {
	
	public Cart createCart(User user);
	
	public String addCartItem(Long userId, AddItemRequest addItemRequest) throws ProductException, CartItemException, UserException;
	
	public Cart findUserCart(Long userId);

}
