package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}