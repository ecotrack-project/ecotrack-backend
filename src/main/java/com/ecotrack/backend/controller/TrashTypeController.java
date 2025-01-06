package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.TrashTypeService;
import com.ecotrack.backend.to.CreateTrashTypeTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trashtype")
public class TrashTypeController {

    @Autowired
    private TrashTypeService trashTypeService;

    /**
     * Create a new trash type
     * @param createTrashTypeTO
     * @return BaseResponseRTO
     */
    @PostMapping
    public ResponseEntity<BaseResponseRTO> createTrashType(@RequestBody @Valid CreateTrashTypeTO createTrashTypeTO) {

        BaseResponseRTO response = trashTypeService.createTrashType(createTrashTypeTO);
        return ResponseEntity.ok(response);

    }

    /**
     * Delete a trash type
     * @param trashtypeId
     * @return BaseResponseRTO
     */
    @DeleteMapping("/{trashtypeId}")
    public ResponseEntity<BaseResponseRTO> deleteTrashType(@RequestParam("trashtypeId") Long trashtypeId) {

        BaseResponseRTO response = trashTypeService.deleteTrashType(trashtypeId);
        return ResponseEntity.ok(response);

    }

    /**
     * Get the list of trash types
     * @return BaseResponseRTO
     */
    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getTrashTypeList() {

        BaseResponseRTO response = trashTypeService.getTrashTypeList();
        return ResponseEntity.ok(response);

    }

}
