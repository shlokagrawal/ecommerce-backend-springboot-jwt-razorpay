package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.model.Product;
import com.shlok.ecommercebackendproject.model.Rating;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.repository.RatingRepository;
import com.shlok.ecommercebackendproject.request.RatingRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RatingServiceImplementation implements RatingService{

    private RatingRepository ratingRepository;
    private ProductService productService;

    public RatingServiceImplementation(RatingRepository ratingRepository, ProductService productService) {
        this.ratingRepository = ratingRepository;
        this.productService = productService;
    }
    @Override
    public Rating createRating(RatingRequest ratingRequest, User user) throws ProductException {
        Product product = productService.findProductById(ratingRequest.getProductId());
        Rating rating = new Rating();
        rating.setProduct(product);
        rating.setUser(user);
        rating.setRating(ratingRequest.getRating());
        rating.setCreatedAt(LocalDateTime.now());
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getProductsRating(Long productId) {
        return ratingRepository.findAllByProduct_Id(productId);
    }
}
