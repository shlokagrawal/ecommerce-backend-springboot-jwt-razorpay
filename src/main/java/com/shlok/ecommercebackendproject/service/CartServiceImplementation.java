package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.CartItemException;
import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.Cart;
import com.shlok.ecommercebackendproject.model.CartItem;
import com.shlok.ecommercebackendproject.model.Product;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.repository.CartRepository;
import com.shlok.ecommercebackendproject.request.AddItemRequest;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImplementation implements CartService{

    private CartRepository cartRepository;
    private CartItemService cartItemService;
    private ProductService productService;

    public CartServiceImplementation(CartRepository cartRepository, CartItemService cartItemService, ProductService productService) {
        this.cartRepository = cartRepository;
        this.cartItemService = cartItemService;
        this.productService = productService;
    }

    @Override
    public Cart createCart(User user) {
        Cart cart = new Cart();
        cart.setUser(user);
        return cartRepository.save(cart);
    }

    @Override
    public String addCartItem(Long userId, AddItemRequest addItemRequest) throws ProductException, UserException, CartItemException {
        
        Cart cart = cartRepository.findByUser_Id(userId);
        Product product = productService.findProductById(addItemRequest.getProductId());

        CartItem isPresent=cartItemService.isCartItemExist(cart, product, addItemRequest.getSize(),userId);

        if(isPresent == null) {
            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setCart(cart);
            cartItem.setQuantity(addItemRequest.getQuantity());
            cartItem.setUserId(userId);


            int price=addItemRequest.getQuantity()*product.getDiscountedPrice();
            cartItem.setPrice(price);
            cartItem.setSize(addItemRequest.getSize());

            CartItem createdCartItem=cartItemService.createCartItem(cartItem);
            cart.getCartItems().add(createdCartItem);
        }else {
            isPresent.setQuantity(isPresent.getQuantity()+addItemRequest.getQuantity());
            isPresent.setPrice(isPresent.getPrice()+(addItemRequest.getQuantity()*product.getDiscountedPrice()));
            CartItem updateCartItem=cartItemService.updateCartItem(userId, isPresent.getId(), isPresent);
            cart.getCartItems().add(updateCartItem);
        }

        return "Item added to cart";

        // this is not similar with sir's code.
    }

    @Override
    public Cart findUserCart(Long userId) {

        Cart cart =	cartRepository.findByUser_Id(userId);

        int totalPrice=0;
        int totalDiscountedPrice=0;
        int totalItem=0;

        for(CartItem cartsItem : cart.getCartItems()) {
            totalPrice+=cartsItem.getPrice();
            totalDiscountedPrice+=cartsItem.getDiscountedPrice();
            totalItem+=cartsItem.getQuantity();
        }

        cart.setTotalPrice(totalPrice);
        cart.setTotalItem(cart.getCartItems().size());
        cart.setTotalDiscountedPrice(totalDiscountedPrice);
        cart.setDiscount(totalPrice-totalDiscountedPrice);

        return cartRepository.save(cart);
    }
}
