package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.CartItemException;
import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.Cart;
import com.shlok.ecommercebackendproject.model.CartItem;
import com.shlok.ecommercebackendproject.model.Product;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.repository.CartItemRepository;
import com.shlok.ecommercebackendproject.repository.CartRepository;
import org.springframework.stereotype.Service;

@Service
public class CartItemServiceImplementation implements CartItemService{

    private CartItemRepository cartItemRepository;
    private UserService userService;
    private CartRepository cartRepository;

    public CartItemServiceImplementation(CartItemRepository cartItemRepository, UserService userService, CartRepository cartRepository) {
        this.cartItemRepository = cartItemRepository;
        this.userService = userService;
        this.cartRepository = cartRepository;
    }

    @Override
    public CartItem createCartItem(CartItem cartItem) {

        cartItem.setQuantity(1);
        cartItem.setPrice(cartItem.getProduct().getPrice()*cartItem.getQuantity());
        cartItem.setDiscountedPrice(cartItem.getProduct().getDiscountedPrice()*cartItem.getQuantity());

        return cartItemRepository.save(cartItem);

    }

    @Override
    public CartItem updateCartItem(Long userId, Long cartItemId, CartItem cartItem) throws CartItemException, UserException {

        CartItem item = findCartItemById(cartItemId);
        User user = userService.findByUserId(item.getUserId());

        if(user.getId().equals(userId)) {

            item.setQuantity(cartItem.getQuantity());
            item.setPrice(item.getQuantity()*item.getProduct().getPrice());
            item.setDiscountedPrice(item.getQuantity()*item.getProduct().getDiscountedPrice());

            return cartItemRepository.save(item);

        }
        else {
            throw new CartItemException("You can't update another user's cart_item");
        }
    }

    @Override
    public CartItem isCartItemExist(Cart cart, Product product, String size, Long userId) {
        CartItem cartItem = cartItemRepository.isCartItemExist(cart, product, size, userId);
        return cartItem;
    }

    @Override
    public void removeCartItem(Long userId, Long cartItemId) throws CartItemException, UserException {

            CartItem cartItem = findCartItemById(cartItemId);
            User user = userService.findByUserId(cartItem.getUserId());

            if(user.getId().equals(userId)) {
                cartItemRepository.delete(cartItem);
            }
            else {
                throw new CartItemException("You can't delete another user's cart_item");
            }
    }

    @Override
    public CartItem findCartItemById(Long cartItemId) throws CartItemException {
        return cartItemRepository.findById(cartItemId).orElseThrow(()->new CartItemException("Cart Item not found with id "+cartItemId));
    }
}
