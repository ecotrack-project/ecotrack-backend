package com.ecotrack.backend.security.models;


import com.ecotrack.backend.service.AdminService;
import com.ecotrack.backend.service.UserDetailsImpl;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@NoArgsConstructor
@Service
public class JwtTokenUtil {

    @Autowired
    private AdminService adminService;

    /**
     * Get the secret key from the file
     * @return String
     */
    public String getSECRET_KEY() {

        byte[] keyBytes = new byte[0];
        try {
            keyBytes = Files.readAllBytes(Paths.get("src/main/java/com/ecotrack/backend/private.key"));
        } catch (IOException ignored) {}

        return new String(keyBytes).trim();
    }

    /**
     * Generate token for user
     * @param email
     * @return Long
     */
    public Long extractIdUser(String email) {
        return this.adminService.getIdAdmin(email);
    }


    public boolean extractAdmin(String token) {
        return (boolean) extractAllClaims(token).get("Admin");
    }


    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }


    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }


    private Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(this.getSECRET_KEY()).parseClaimsJws(token).getBody();
    }

    /**
     * Check if the token is expired
     * @param token
     * @return Boolean
     */
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Generate token for user
     * @param adminDetails
     * @return String
     */
    public String generateToken(UserDetailsImpl adminDetails) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("idAdmin", adminDetails.getIdAdmin());
        Map<String, Object> header_token = new HashMap<>();
        header_token.put("typ", "JWT");
        return createToken(claims, header_token, adminDetails.getUsername());
    }


    /**
     * Create token
     * @param claims
     * @param header_token
     * @param subject
     * @return String
     */
    private String createToken(Map<String, Object> claims, Map<String, Object> header_token, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setHeader(header_token)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 180 * 60 * 10 * 1000))  // current time + 3600sec =  current time + 1Hour
                .signWith(SignatureAlgorithm.HS256, this.getSECRET_KEY()).compact();
    }

    /**
     * Validate token
     * @param token
     * @param userDetails
     * @return Boolean
     */
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String email = extractEmail(token);
        return (email.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

}