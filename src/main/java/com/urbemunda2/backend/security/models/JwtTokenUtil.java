package com.urbemunda2.backend.security.models;


import com.urbemunda2.backend.service.AdminService;
import com.urbemunda2.backend.service.UserDetailsImpl;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@NoArgsConstructor
@Service
public class JwtTokenUtil {

    //private final String SECRET_KEY = "jwt.private.key";
    private final String SECRET_KEY = String.valueOf(new File("../../private.key"));
    @Autowired
    private AdminService adminService;

    public String getSECRET_KEY() {
        return SECRET_KEY;
    }


    //  METODI extract id admin con email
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
        return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }


    // Metodo che crea un JWT prendendo un user
    public String generateToken(UserDetailsImpl adminDetails) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("idAdmin", adminDetails.getIdAdmin());  /** NON SERVE PIU*/
        Map<String, Object> header_token = new HashMap<>();
        header_token.put("typ", "JWT");
        return createToken(claims, header_token, adminDetails.getUsername());
    }


    private String createToken(Map<String, Object> claims, Map<String, Object> header_token, String subject) {
        return Jwts.builder().setClaims(claims).setHeader(header_token).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 180 * 60 * 10 * 1000))  // current time + 3600sec =  current time + 1Hour
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY).compact();
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String email = extractEmail(token);
        return (email.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

}