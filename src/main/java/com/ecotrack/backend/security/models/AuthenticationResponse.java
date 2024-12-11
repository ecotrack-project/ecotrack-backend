package com.ecotrack.backend.security.models;

import java.io.Serializable;


public class AuthenticationResponse implements Serializable {

    private final String jwt;
    private final Long adminId;

    //costruttore
    public AuthenticationResponse(String jwt, Long adminId) {
        this.jwt = jwt;
        this.adminId = adminId;

    }

    //getter
    public String getJwt() {
        return jwt;
    }

    public Long getAdminId() {
        return adminId;
    }

}