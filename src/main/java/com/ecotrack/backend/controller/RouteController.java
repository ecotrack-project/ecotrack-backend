package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.RouteService;
import com.ecotrack.backend.service.TrashcanService;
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

    //to do: bisogna verificare a backend la zona dell'amministratore che richiede la lista di trashcan pieni, attualmente è settata la zona 1 (vedere in TrashcanRepository)
    @GetMapping("/collect/{trashTypeId}")
    public ResponseEntity<BaseResponseRTO> getTrashcanListRoutebyFillingLevel(@PathVariable("trashTypeId") Long trashTypeId) {

        BaseResponseRTO response = routeService.getTrashcanListRoutebyFillingLevel(trashTypeId);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/lowbattery/{zoneId}")
    public ResponseEntity<BaseResponseRTO> getTrashcanListRoutebyLowBatteryLevel(@PathVariable("zoneId") Long zoneId) {

        BaseResponseRTO response = routeService.getTrashcanListRoutebyLowBatteryLevel(zoneId);
        return ResponseEntity.ok(response);

    }


}

