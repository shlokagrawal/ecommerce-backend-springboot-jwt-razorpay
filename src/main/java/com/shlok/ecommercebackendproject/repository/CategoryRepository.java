package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Category findByName(String name);

    Category findByNameAndParentCategoryName(String name, String parentCategoryName);
}