package com.shlok.ecommercebackendproject.controller;

import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.Rating;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.request.RatingRequest;
import com.shlok.ecommercebackendproject.service.RatingService;
import com.shlok.ecommercebackendproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private RatingService ratingService;
    private UserService userService;

    public RatingController(RatingService ratingService, UserService userService) {
        this.ratingService = ratingService;
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<Rating> createRatingHandler(@RequestBody RatingRequest ratingRequest, @RequestHeader("Authorization") String jwt) throws ProductException, UserException {
        User user = userService.findUserProfileByJwt(jwt);
        Rating rating = ratingService.createRating(ratingRequest, user);
        return new ResponseEntity<>(rating, HttpStatus.ACCEPTED);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Rating>> getProductsRatingHandler(@PathVariable Long productId){
        List<Rating> ratings=ratingService.getProductsRating(productId);
        return new ResponseEntity<>(ratings,HttpStatus.OK);
    }

}
