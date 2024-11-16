package com.urbemunda2.backend.security.filters;
import com.urbemunda2.backend.security.models.JwtTokenUtil;

import com.urbemunda2.backend.service.AdminService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@Component
public class JwtTokenFilter extends OncePerRequestFilter {

    //Field
    private final JwtTokenUtil jwtTokenUtil;
    private final AdminService adminService;
    private String tokenJwt;   // conservo questo token perche mi serve per il metodo post report




    @Autowired
    public JwtTokenFilter(JwtTokenUtil jwtTokenUtil, AdminService adminService) {
        this.jwtTokenUtil = jwtTokenUtil;
        this.adminService = adminService;
    }



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // Get authorization header and validate
        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        String email = null;
        String jwtToken = null;

       /* if (isEmpty(authHeader) || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }*/

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            //jwtToken = authHeader.substring(7);
            jwtToken = authHeader.split(" ")[1].trim();
            email = this.jwtTokenUtil.extractEmail(jwtToken);
        }


       /* NEW
       // Get jwtToken token and validate
        final String token = authHeader.split(" ")[1].trim();
        UserDetails userDetails = this.userDetailsService.loadUserByUsername(email);
        if (!jwtTokenUtil.validateToken(jwtToken, userDetails) ){
            filterChain.doFilter(request, response);
            return;
        }*/


        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // Get user identity and set it on the spring security context
            UserDetails userDetails = this.adminService.loadUserByUsername(email);

            if (this.jwtTokenUtil.validateToken(jwtToken, userDetails) ) {

                 setTokenJwt(jwtToken); // set la variabile
                UsernamePasswordAuthenticationToken usernamePassAuthToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                usernamePassAuthToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(usernamePassAuthToken);


            }

        }


        filterChain.doFilter(request, response);
    }




    //Getter & setter
    public JwtTokenUtil getJwtTokenUtil() {
        return jwtTokenUtil;
    }

    public AdminService getAdminService() {
        return adminService;
    }

    public String getTokenJwt() {
        return tokenJwt;
    }

    public void setTokenJwt(String tokenJwt) {
        this.tokenJwt = tokenJwt;
    }
}