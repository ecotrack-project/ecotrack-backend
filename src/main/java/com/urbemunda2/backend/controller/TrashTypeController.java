package com.urbemunda2.backend.controller;

import com.urbemunda2.backend.rto.BaseResponseRTO;
import com.urbemunda2.backend.service.TrashTypeService;
import com.urbemunda2.backend.to.CreateTrashTypeTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trashtype")
public class TrashTypeController {

    @Autowired
    private TrashTypeService trashTypeService;

    @PostMapping
    public ResponseEntity<BaseResponseRTO> createTrashType(@RequestBody CreateTrashTypeTO createTrashTypeTO) {

        BaseResponseRTO response = trashTypeService.createTrashType(createTrashTypeTO);

        if (ObjectUtils.isEmpty(response.getErrorRTO())) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);

    }

    @DeleteMapping
    public ResponseEntity<BaseResponseRTO> deleteTrashType(@RequestBody CreateTrashTypeTO createTrashTypeTO) {

        BaseResponseRTO response = trashTypeService.deleteTrashType(createTrashTypeTO);

        if (ObjectUtils.isEmpty(response.getErrorRTO())) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);

    }

    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getTrashTypeList() {

        BaseResponseRTO response = trashTypeService.getTrashTypeList();

        if (ObjectUtils.isEmpty(response.getErrorRTO())) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

}
