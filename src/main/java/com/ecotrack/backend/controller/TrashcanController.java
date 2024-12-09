package com.ecotrack.backend.controller;


import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.TrashcanService;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trashcan")
public class TrashcanController {

    @Autowired
    private TrashcanService trashcanService;

    @PostMapping("/create")
    public ResponseEntity<BaseResponseRTO> createTrashcan(@RequestBody @Valid CreateTrashcanTO createTrashcanTO) {

        BaseResponseRTO response = trashcanService.createTrashcan(createTrashcanTO);
        return ResponseEntity.ok(response);

    }

    @PutMapping("/list")
    public ResponseEntity<BaseResponseRTO> updateTrashcanList(@RequestBody List<UpdateTrashcanTO> updateTrashcanTOList) {

        BaseResponseRTO response = trashcanService.updateTrashcanList(updateTrashcanTOList);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getTrashcanList() {

        BaseResponseRTO response = trashcanService.getTrashcanList();
        return ResponseEntity.ok(response);

    }

    @GetMapping("/list/{trashTypeId}")
    public ResponseEntity<BaseResponseRTO> getTrashcanListByTrashType(@PathVariable("trashTypeId") Long trashTypeId) {

        BaseResponseRTO response = trashcanService.getTrashcanListByTrashType(trashTypeId);
        return ResponseEntity.ok(response);

    }


    @DeleteMapping("/{trashcanId}")
    public ResponseEntity<BaseResponseRTO> deleteTrashcan(@PathVariable("trashcanId") Long trashcanId) {

        BaseResponseRTO response = trashcanService.deleteTrashcan(trashcanId);
        return ResponseEntity.ok(response);

    }

}
