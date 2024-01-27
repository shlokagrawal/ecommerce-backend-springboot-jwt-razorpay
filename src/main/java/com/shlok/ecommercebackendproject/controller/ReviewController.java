package com.shlok.ecommercebackendproject.controller;

import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.Review;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.request.ReviewRequest;
import com.shlok.ecommercebackendproject.service.ReviewService;
import com.shlok.ecommercebackendproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private ReviewService reviewService;
    private UserService userService;

    public ReviewController(ReviewService reviewService,UserService userService) {
        this.reviewService=reviewService;
        this.userService=userService;
    }

    @PostMapping("/create")
    public ResponseEntity<Review> createReviewHandler(@RequestBody ReviewRequest reviewRequest, @RequestHeader("Authorization") String jwt) throws UserException, ProductException {
        User user = userService.findUserProfileByJwt(jwt);
        System.out.println("product id "+reviewRequest.getProductId()+" - "+reviewRequest.getReview());
        Review review = reviewService.createReview(reviewRequest, user);
        System.out.println("product review "+reviewRequest.getReview());
        return new ResponseEntity<Review>(review, HttpStatus.ACCEPTED);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getProductsReviewHandler(@PathVariable Long productId){
        List<Review> reviews = reviewService.getAllReview(productId);
        return new ResponseEntity<List<Review>>(reviews,HttpStatus.OK);
    }
}
