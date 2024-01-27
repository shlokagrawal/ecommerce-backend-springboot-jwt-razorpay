package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findAllByProduct_Id(Long productId);
    // this is not similar with sir's code.
}