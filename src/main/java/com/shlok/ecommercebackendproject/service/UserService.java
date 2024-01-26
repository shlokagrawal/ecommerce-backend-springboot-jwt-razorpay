package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.User;
import org.springframework.stereotype.Service;


public interface UserService {
    public User findByUserId(Long userId) throws UserException;
    public User findUserProfileByJwt(String jwt) throws UserException;
}
