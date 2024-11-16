package com.urbemunda2.backend.service;

import com.urbemunda2.backend.repository.ZoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoneService {

    @Autowired
    private ZoneRepository zoneRepository;

    public List<List<Double>> getZonesList(){
        return zoneRepository.findZoneList();
    }

}
