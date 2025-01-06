package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    /**
     * Get the list of routes
     * @return
     */
    @GetMapping("/collect/{trashTypeId}")
    public ResponseEntity<BaseResponseRTO> getTrashcanListRoutebyFillingLevel(@PathVariable("trashTypeId") Long trashTypeId) {

        BaseResponseRTO response = routeService.getTrashcanListRoutebyFillingLevel(trashTypeId);
        return ResponseEntity.ok(response);

    }

    /**
     * Get the list of routes
     * @return
     */
    @GetMapping("/lowbattery/{zoneId}")
    public ResponseEntity<BaseResponseRTO> getTrashcanListRoutebyLowBatteryLevel(@PathVariable("zoneId") Long zoneId) {

        BaseResponseRTO response = routeService.getTrashcanListRoutebyLowBatteryLevel(zoneId);
        return ResponseEntity.ok(response);

    }


}

