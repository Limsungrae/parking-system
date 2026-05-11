package com.parking.demo.service;

import com.parking.demo.dto.ExitResponseDto;
import com.parking.demo.entity.ParkingRecord;
import com.parking.demo.entity.Vehicle;
import com.parking.demo.repository.ParkingRecordRepository;
import com.parking.demo.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingRecordService {

    private final ParkingRecordRepository parkingRecordRepository;
    private final VehicleRepository vehicleRepository;

    public ParkingRecordService(
            ParkingRecordRepository parkingRecordRepository,
            VehicleRepository vehicleRepository
    ) {
        this.parkingRecordRepository = parkingRecordRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // 입차
    public ParkingRecord enter(Long vehicleId) {

        Vehicle vehicle =
                vehicleRepository.findById(vehicleId)
                        .orElseThrow();

        ParkingRecord record = ParkingRecord.builder()
                .vehicle(vehicle)
                .entryTime(LocalDateTime.now())
                .status("PARKED")
                .build();

        return parkingRecordRepository.save(record);
    }

    // 출차 (DTO 버전 ONLY)
    public ExitResponseDto exit(Long parkingId) {

        ParkingRecord record =
                parkingRecordRepository.findById(parkingId)
                        .orElseThrow();

        LocalDateTime exitTime = LocalDateTime.now();

        record.setExitTime(exitTime);
        record.setStatus("EXIT");

        Duration duration =
                Duration.between(record.getEntryTime(), exitTime);

        long minutes = duration.toMinutes();
        long fee = ((minutes / 10) + 1) * 1000;

        parkingRecordRepository.save(record);

        return ExitResponseDto.builder()
                .parkingId(record.getId())
                .carNumber(record.getVehicle().getCarNumber())
                .parkingMinutes(minutes)
                .fee(fee)
                .build();
    }

    // 현재 주차중 차량
    public List<ParkingRecord> currentCars() {
        return parkingRecordRepository.findByStatus("PARKED");
    }
}