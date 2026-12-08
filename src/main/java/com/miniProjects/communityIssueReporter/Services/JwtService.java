package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Entities.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private  String secret;
    @Value("${jwt.expiration}")
    private  long expiration;

    private  SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);

            return Keys.hmacShaKeyFor(keyBytes);
        }
    private Claims extractAllClaims(String token) {

    return Jwts.parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
}
    public String extractEmail(String token) {

    return extractAllClaims(token).getSubject();
}
        public  String generateToken(User user) {

            return Jwts.builder()
                    .subject(user.getEmail())
                    .issuedAt(new Date())
                    .expiration(
                            new Date(System.currentTimeMillis() + expiration)
                    )
                    .signWith(getSigningKey())
                    .compact();
        }
    }

