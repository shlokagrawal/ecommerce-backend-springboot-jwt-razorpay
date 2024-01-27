package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.model.Review;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.request.ReviewRequest;

import java.util.List;

public interface ReviewService {
    public Review createReview(ReviewRequest reviewRequest, User user) throws ProductException;

    public List<Review> getAllReview(Long productId);
}

