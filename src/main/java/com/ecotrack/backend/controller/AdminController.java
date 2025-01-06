package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.AdminService;
import com.ecotrack.backend.to.CreateAdminTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * Create a new admin
     * @param createAdminTO
     * @return BaseResponseRTO
     */
    @PostMapping("/create")
    public ResponseEntity<BaseResponseRTO> createAdmin(@RequestBody @Valid CreateAdminTO createAdminTO) {

        BaseResponseRTO response = this.adminService.createAdmin(createAdminTO);
        return ResponseEntity.ok(response);

    }

    /**
     * Get the list of admins
     * @return BaseResponseRTO
     */
    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getAdminList() {

        BaseResponseRTO response = this.adminService.getAdminRTOList();
        return ResponseEntity.ok(response);

    }
}
