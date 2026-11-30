package com.example.demo.controller;

import com.example.demo.model.Transport;
import com.example.demo.service.TransportService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transports")
public class TransportController {

    private final TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    @GetMapping
    public List<Transport> getAllTransports() {
        return transportService.fetchAllRecords();
    }

    @GetMapping("/{id}")
    public Transport getTransportById(@PathVariable Long id) {
        return transportService.locateVehicleById(id);
    }

    @PostMapping
    public Transport createTransport(@RequestBody Transport transport) {
        return transportService.registerVehicle(transport);
    }

    @PutMapping("/{id}")
    public Transport updateTransport(@PathVariable Long id, @RequestBody Transport transport) {
        return transportService.modifyVehicleDetails(id, transport);
    }

    @DeleteMapping("/{id}")
    public String deleteTransport(@PathVariable Long id) {
        boolean deleted = transportService.removeVehicleFromRegistry(id);

        if (deleted) {
            return "Transport deleted successfully!";
        } else {
            return "Transport not found!";
        }
    }
}