package com.shlok.ecommercebackendproject.service;

import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.repository.UserRepository;
import com.shlok.ecommercebackendproject.security.JwtProvider;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplementation implements UserService{

    private UserRepository userRepository;
    private JwtProvider jwtProvider;

    public UserServiceImplementation(UserRepository userRepository, JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.jwtProvider = jwtProvider;
    }

    @Override
    public User findByUserId(Long userId) throws UserException {
        return userRepository.findById(userId).orElseThrow(() -> new UserException("User not found with id: " + userId));
    }

    @Override
    public User findUserProfileByJwt(String jwt) throws UserException {
        String email = jwtProvider.getEmailFromJwt(jwt);
        return userRepository.findByEmail(email).orElseThrow(() -> new UserException("User not found with email: " + email));
    }
}
