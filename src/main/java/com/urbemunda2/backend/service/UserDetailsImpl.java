
package com.urbemunda2.backend.service;
import com.urbemunda2.backend.entity.Admin;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
public class UserDetailsImpl implements UserDetails {

    protected Long idAdmin;
    private String email;
    protected String password;

    private List<GrantedAuthority> authorities = new ArrayList<>();

    // Costruttore vuoto
    public UserDetailsImpl() {
    }

    // Costruttore
    public UserDetailsImpl(Admin admin) {
        this.idAdmin = admin.getId();
        this.email = admin.getEmail();
        this.password = admin.getPassword();
        //this.authorities.add(new SimpleGrantedAuthority("ADMIN"));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }



    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
