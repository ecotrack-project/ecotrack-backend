package com.urbemunda2.backend.controller;

import com.urbemunda2.backend.security.models.JwtTokenUtil;

import com.urbemunda2.backend.entity.Admin;
import com.urbemunda2.backend.repository.AdminRepository;
import com.urbemunda2.backend.service.UserDetailsImpl;
import com.urbemunda2.backend.service.AdminService;
import com.urbemunda2.backend.security.models.AuthenticationRequest;
import com.urbemunda2.backend.security.models.AuthenticationResponse;
import com.urbemunda2.backend.rto.ErrorRTO;
import com.urbemunda2.backend.rto.BaseResponseRTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;




@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping(value = "/authenticate")
public class AuthenticateController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private  AdminService adminService;
    @Autowired
    private AdminRepository adminRepository;



    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    // Autenticazione con email e password
    @PostMapping("/login")
    public ResponseEntity<Object> createAuthenticationToken(@RequestBody @Valid AuthenticationRequest authRequest) {

        try {

            //Verifico l'account
            this.authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));

            //Creo una oggetto della classe userDetails
            UserDetailsImpl adminDetails = this.adminService.loadUserByUsername(authRequest.getEmail());

            // Creo il Token JWT
            String jwt = this.jwtTokenUtil.generateToken(adminDetails);
            Long idAdmin = this.jwtTokenUtil.extractIdUser(jwtTokenUtil.extractEmail(jwt));
            return ResponseEntity.ok(new AuthenticationResponse(jwt,idAdmin));


        } catch (BadCredentialsException ex) {

            ErrorRTO errorRTO = new ErrorRTO("Error Credentials");

            return new ResponseEntity<>(new BaseResponseRTO( null, errorRTO), HttpStatus.UNAUTHORIZED);

        }
    }
}