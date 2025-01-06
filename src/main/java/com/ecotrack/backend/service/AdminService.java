package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.Admin;
import com.ecotrack.backend.entity.Zone;
import com.ecotrack.backend.exception.admin.AdminAlreadyExistsException;
import com.ecotrack.backend.exception.admin.AdminNotFoundException;
import com.ecotrack.backend.exception.zone.ZoneNotFoundException;
import com.ecotrack.backend.repository.AdminRepository;
import com.ecotrack.backend.repository.ZoneRepository;
import com.ecotrack.backend.rto.AdminRTO;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.to.CreateAdminTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AdminService implements UserDetailsService {


    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ZoneRepository zoneRepository;


    /**
     * Create a new Admin
     * @param createAdminTO
     * @return BaseResponseRTO
     */
    public BaseResponseRTO createAdmin(CreateAdminTO createAdminTO) {

        Admin alreadyExistingAdmin = this.adminRepository.findAdminByEmail(createAdminTO.getEmail());

        if (alreadyExistingAdmin != null) {
            throw new AdminAlreadyExistsException("Email already in use");
        }

        Zone adminZone = zoneRepository.findZoneById((long) createAdminTO.getZone());

        if (adminZone == null) {
            throw new ZoneNotFoundException("Insert a valid zone between 1 and 8");
        }

        Admin admin = new Admin();
        admin.setName(createAdminTO.getName());
        admin.setSurname(createAdminTO.getSurname());
        admin.setEmail(createAdminTO.getEmail());
        admin.setPassword(passwordEncoder().encode(createAdminTO.getPassword()));
        admin.setZone(adminZone);

        this.adminRepository.save(admin);

        return new BaseResponseRTO("Admin created correctly", null);

    }


    /**
     * Get the list of all Admins
     * @return BaseResponseRTO
     */
    public BaseResponseRTO getAdminRTOList() {

        List<AdminRTO> adminRTOList = this.adminRepository.findAdminRTOList();

        if (adminRTOList.isEmpty()) {
            throw new AdminNotFoundException("No Admins found");
        }

        return new BaseResponseRTO(adminRTOList, null);

    }

    /**
     * Get the Admin id by email
     * @param email
     * @return Long
     */
    public Long getIdAdmin(String email) {
        return this.adminRepository.findIdAdminByEmail(email);
    }


    /**
     * Return the BCryptPasswordEncoder, used to encode the password
     * @return BCryptPasswordEncoder
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


/**
     * Load the user by email
     * @param email
     * @return UserDetailsImpl
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetailsImpl loadUserByUsername(String email) throws UsernameNotFoundException {

        Admin user = this.adminRepository.findAdminByEmail(email);

        if (user != null) {
            return new UserDetailsImpl(user);
        } else {
            throw new UsernameNotFoundException("Not found: " + email);
        }

    }

}
