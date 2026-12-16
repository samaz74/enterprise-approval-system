package io.github.samaz74.approval.security.jwt;

import io.github.samaz74.approval.identity.domain.enums.Role;
import io.github.samaz74.approval.security.config.JwtProperties;
import io.github.samaz74.approval.identity.domain.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.JwtException;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HexFormat;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtService {

    private final JwtProperties jwtProperties;
    private SecretKey getSecretKey(){return Keys.hmacShaKeyFor(jwtProperties.getSecretKey().getBytes());
    }
    private SecretKey secretKey;
    @PostConstruct
    public void init(){
        secretKey = getSecretKey();
    }


    public String generateToken(String email, Role role){
        String id = UUID.randomUUID().toString();
        return Jwts.builder().subject(email).claim("ROLE_",role).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+jwtProperties.getExpiration())).signWith(secretKey).id(id).compact();
    }

    public String extractEmail(String token){
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload().getSubject();
    }

    public LocalDateTime expiration(String token){
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload().getExpiration().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    public boolean isTokenValid(String token){
        try{
            Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
            return true;
        }catch (IllegalArgumentException|JwtException e){
            return false;
        }
    }
    public String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm is not available", e);
        }
    }
}
