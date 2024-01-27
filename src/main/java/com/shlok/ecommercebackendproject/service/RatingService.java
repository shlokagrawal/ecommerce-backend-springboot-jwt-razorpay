package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.model.Rating;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.request.RatingRequest;

import java.util.List;

public interface RatingService {
    public Rating createRating(RatingRequest ratingRequest, User user) throws ProductException;

    public List<Rating> getProductsRating(Long productId);

}
