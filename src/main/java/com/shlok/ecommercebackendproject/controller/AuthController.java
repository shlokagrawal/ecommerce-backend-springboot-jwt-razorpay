package com.shlok.ecommercebackendproject.controller;

import com.shlok.ecommercebackendproject.exception.UserException;
import com.shlok.ecommercebackendproject.model.User;
import com.shlok.ecommercebackendproject.repository.UserRepository;
import com.shlok.ecommercebackendproject.request.LoginRequest;
import com.shlok.ecommercebackendproject.response.AuthResponse;
import com.shlok.ecommercebackendproject.security.JwtProvider;
import com.shlok.ecommercebackendproject.service.CartService;
import com.shlok.ecommercebackendproject.service.CustomUserDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtProvider JwtProvider;
    private CustomUserDetails customUserDetails;
    private CartService cartService;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder,  JwtProvider JwtProvider, CustomUserDetails customUserDetails, CartService cartService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.JwtProvider = JwtProvider;
        this.customUserDetails = customUserDetails;
        this.cartService = cartService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUserHandler(@RequestBody User user) throws UserException {

        String email = user.getEmail();
        String password = user.getPassword();
        String firstName = user.getFirstName();
        String lastName = user.getLastName();

        User isEmailExist = userRepository.findByEmail(email).orElse(null);

        if(isEmailExist != null) {
            throw new UserException("Email Already Exists!");
        }

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);

        User savedUser = userRepository.save(newUser);

        cartService.createCart(savedUser); // create cart for new user.

        Authentication authentication = new UsernamePasswordAuthenticationToken(savedUser.getEmail(), savedUser.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwtToken = JwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse(jwtToken, "Signup successful!");

        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUserHandler(@RequestBody LoginRequest loginRequest){

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        Authentication authentication = authenticate(username, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwtToken = JwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse(jwtToken, "Login successful!");

        return ResponseEntity.ok(authResponse);
    }

    private Authentication authenticate(String username, String password) {

        UserDetails userDetails = customUserDetails.loadUserByUsername(username);

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid password! Please enter correct password.");
        }

        Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        return authentication;
    }
}
