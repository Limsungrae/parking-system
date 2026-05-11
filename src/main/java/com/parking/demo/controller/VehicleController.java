package com.parking.demo.controller;

import com.parking.demo.entity.Vehicle;
import com.parking.demo.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // 차량 등록 (API)
    @PostMapping
    public Vehicle create(@RequestBody Vehicle vehicle) {
        return vehicleService.create(vehicle);
    }

    // 전체 조회
    @GetMapping
    public List<Vehicle> findAll() {
        return vehicleService.findAll();
    }

    // 수정
    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Long id,
                          @RequestBody Vehicle vehicle) {
        return vehicleService.update(id, vehicle);
    }

    // 삭제
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        vehicleService.delete(id);
        return "삭제 완료";
    }
}