package com.shlok.ecommercebackendproject.controller;

import com.shlok.ecommercebackendproject.exception.CartItemException;
import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.Cart;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.request.AddItemRequest;
import com.shlok.ecommercebackendproject.response.ApiResponse;
import com.shlok.ecommercebackendproject.service.CartService;
import com.shlok.ecommercebackendproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private CartService cartService;
    private UserService userService;

    public CartController(CartService cartService,UserService userService) {
        this.cartService=cartService;
        this.userService=userService;
    }

    @GetMapping("/")
    public ResponseEntity<Cart> findUserCartHandler(@RequestHeader("Authorization") String jwt) throws UserException {
        User user = userService.findUserProfileByJwt(jwt);
        Cart cart = cartService.findUserCart(user.getId());
        System.out.println("cart - "+cart.getUser().getEmail());
        return new ResponseEntity<Cart>(cart, HttpStatus.OK);
    }

    @PutMapping("/add")
    public ResponseEntity<ApiResponse> addItemToCart(@RequestBody AddItemRequest addItemRequest, @RequestHeader("Authorization") String jwt) throws UserException, ProductException, CartItemException {
        User user = userService.findUserProfileByJwt(jwt);
        cartService.addCartItem(user.getId(), addItemRequest);
        ApiResponse apiResponse = new ApiResponse("Item Added To Cart Successfully",true);
        return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.ACCEPTED);
    }

}
