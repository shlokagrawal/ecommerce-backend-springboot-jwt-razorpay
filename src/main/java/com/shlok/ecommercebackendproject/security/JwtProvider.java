package com.shlok.ecommercebackendproject.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtProvider {
    private SecretKey key= Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes());

    // to generate jwt.
    public String generateToken(Authentication authentication) {
        String jwt = Jwts.builder()
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime()+846000000))
                .claim("email", authentication.getName())
                .signWith(key)
                .compact();

        return jwt;
    }

    // to get email from jwt.
    public String getEmailFromJwt(String jwt) {
        jwt=jwt.substring(7);
        String email=Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(jwt).getBody().get("email").toString();
        return email;
    }

}
