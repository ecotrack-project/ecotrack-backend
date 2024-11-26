package com.ecotrack.backend.controller;


import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.TrashcanService;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trashcan")
public class TrashcanController {

    @Autowired
    private TrashcanService trashcanService;


    @PostMapping("/create")
    public ResponseEntity<BaseResponseRTO> createTrashcan(@RequestBody CreateTrashcanTO createTrashcanTO) {

        BaseResponseRTO response = trashcanService.createTrashcan(createTrashcanTO);

        if (response.getErrorRTO() != null) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }

    
    @PutMapping("/{trashcanId}")
    public ResponseEntity<BaseResponseRTO> updateTrashcan(@PathVariable("trashcanId") Long trashcanId, @RequestBody UpdateTrashcanTO updateTrashcanTO) {

        BaseResponseRTO response = trashcanService.updateTrashcan(trashcanId, updateTrashcanTO);

        if (response.getErrorRTO() != null) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getTrashcanList() {
        BaseResponseRTO response = trashcanService.getTrashcanList();

        if (response.getErrorRTO() != null) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }



    @DeleteMapping("/{trashcanId}")
    public ResponseEntity<BaseResponseRTO> deleteTrashcan(@PathVariable("trashcanId") Long trashcanId) {

        BaseResponseRTO response = trashcanService.deleteTrashcan(trashcanId);

        if (response.getErrorRTO() != null) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }

}
