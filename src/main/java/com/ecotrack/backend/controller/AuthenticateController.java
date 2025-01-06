package com.ecotrack.backend.controller;

import com.ecotrack.backend.repository.AdminRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import com.ecotrack.backend.security.models.AuthenticationRequest;
import com.ecotrack.backend.security.models.AuthenticationResponse;
import com.ecotrack.backend.security.models.JwtTokenUtil;
import com.ecotrack.backend.service.AdminService;
import com.ecotrack.backend.service.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping(value = "/authenticate")
public class AuthenticateController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private AdminService adminService;
    @Autowired
    private AdminRepository adminRepository;


    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    /**
     * Create a new authentication token
     * @param authRequest
     * @return ResponseEntity<Object>
     */
    @PostMapping("/login")
    public ResponseEntity<Object> createAuthenticationToken(@RequestBody @Valid AuthenticationRequest authRequest) {

        try {

            //Verifico l'account
            this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));

            //Creo una oggetto della classe userDetails
            UserDetailsImpl adminDetails = this.adminService.loadUserByUsername(authRequest.getEmail());

            // Creo il Token JWT
            String jwt = this.jwtTokenUtil.generateToken(adminDetails);
            Long idAdmin = this.jwtTokenUtil.extractIdUser(jwtTokenUtil.extractEmail(jwt));
            System.out.println("ID ADMIN: " + idAdmin);
            return ResponseEntity.ok(new AuthenticationResponse(jwt, idAdmin));


        } catch (BadCredentialsException ex) {

            ErrorRTO errorRTO = new ErrorRTO("Error Credentials");

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTO), HttpStatus.UNAUTHORIZED);

        }
    }
}