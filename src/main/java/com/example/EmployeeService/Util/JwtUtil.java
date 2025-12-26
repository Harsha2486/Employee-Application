package com.example.EmployeeService.Util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
        private final SecretKey key = Keys.hmacShaKeyFor("thisIsASecretKeyForJwtTokenGeneration1234!@#".getBytes());
        private final long expiration = 60 * 60 *100;

        public String generateToken(String username){
            Date now = new Date();
            Date expiry = new Date(now.getTime() + expiration);
            return Jwts.builder()
                    .signWith(key,SignatureAlgorithm.HS256)
                    .setSubject(username)
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + expiration))
                    .compact();
        }

        public boolean validateToken(String token, UserDetails userDetails){
                final String username = parseClaims(token).getSubject();
                return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));

        }

        public boolean isTokenExpired(String token){
            final Date expiration = parseClaims(token).getExpiration();
            return expiration.before(new Date());
        }

        private Claims parseClaims(String token){

            return Jwts.parserBuilder()
                    .setSigningKey(key).build().parseClaimsJws(token)
                    .getBody();
        }

        public String extractUserName(String token){
            return parseClaims(token).getSubject();
        }
}
