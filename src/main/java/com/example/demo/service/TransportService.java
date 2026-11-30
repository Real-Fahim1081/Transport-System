package com.example.demo.service;

import com.example.demo.model.Transport;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service 
public class TransportService {

    private final List<Transport> registry = new ArrayList<>(); 
    private Long currentIdSequence = 1L; 

    public List<Transport> fetchAllRecords() {
        return new ArrayList<>(registry);
    }

    public Transport locateVehicleById(Long vehicleId) {
        return registry.stream()
                .filter(vehicle -> vehicle.getId().equals(vehicleId))
                .findFirst()
                .orElse(null); 
    }

    public Transport registerVehicle(Transport newVehicle) {
        newVehicle.setId(currentIdSequence);
        currentIdSequence = currentIdSequence + 1;
        registry.add(newVehicle);
        return newVehicle;
    }

    public Transport modifyVehicleDetails(Long targetId, Transport incomingData) {
        Transport matchingProfile = locateVehicleById(targetId);

        if (matchingProfile != null) {
            matchingProfile.setBusNumber(incomingData.getBusNumber());
            matchingProfile.setRouteName(incomingData.getRouteName());
            matchingProfile.setDriverName(incomingData.getDriverName());
            matchingProfile.setCapacity(incomingData.getCapacity());
            matchingProfile.setSchedule(incomingData.getSchedule());
            matchingProfile.setSemester(incomingData.getSemester());
        }

        return matchingProfile;
    }

    public boolean removeVehicleFromRegistry(Long targetId) {
        return registry.removeIf(item -> item.getId().equals(targetId));
    }
}