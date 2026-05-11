package com.parking.demo.controller;

import com.parking.demo.entity.Vehicle;
import com.parking.demo.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class VehicleWebController {

    private final VehicleService vehicleService;

    public VehicleWebController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // 웹 차량 등록
    @PostMapping("/vehicle/web")
    public String createWeb(@RequestParam String carNumber) {

        Vehicle vehicle = new Vehicle();
        vehicle.setCarNumber(carNumber);

        vehicleService.create(vehicle);

        return "redirect:/";
    }
}