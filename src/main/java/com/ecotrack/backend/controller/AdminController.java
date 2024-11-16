package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.AdminService;
import com.ecotrack.backend.to.CreateAdminTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/create")
    public ResponseEntity<BaseResponseRTO> createAdmin(@RequestBody CreateAdminTO createAdminTO) {

        BaseResponseRTO response = this.adminService.createAdmin(createAdminTO);

        if (!ObjectUtils.isEmpty(response.getErrorRTO())) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);

    }

    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getAdminList() {

        BaseResponseRTO response = this.adminService.getAdminRTOList();

        if (!ObjectUtils.isEmpty(response.getErrorRTO())) {
            return ResponseEntity.badRequest().body(response);
        }
        return ResponseEntity.ok(response);
    }
}
