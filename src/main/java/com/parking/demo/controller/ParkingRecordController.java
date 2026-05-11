package com.parking.demo.controller;

import com.parking.demo.dto.ExitResponseDto;
import com.parking.demo.entity.ParkingRecord;
import com.parking.demo.service.ParkingRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking")
public class ParkingRecordController {

    private final ParkingRecordService parkingRecordService;

    public ParkingRecordController(ParkingRecordService parkingRecordService) {
        this.parkingRecordService = parkingRecordService;
    }

    // 입차 API
    @PostMapping("/enter/{vehicleId}")
    public ParkingRecord enterApi(@PathVariable Long vehicleId) {
        return parkingRecordService.enter(vehicleId);
    }

    // 출차 API
    @PostMapping("/exit/{parkingId}")
    public ExitResponseDto exitApi(@PathVariable Long parkingId) {
        return parkingRecordService.exit(parkingId);
    }

    // 현재 주차 조회
    @GetMapping("/current")
    public List<ParkingRecord> currentCars() {
        return parkingRecordService.currentCars();
    }
}