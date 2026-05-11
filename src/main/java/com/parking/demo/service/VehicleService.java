package com.parking.demo.service;

import com.parking.demo.entity.Vehicle;
import com.parking.demo.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle create(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    //** 업데이트(수정) 기능추가//

    public Vehicle update(Long id, Vehicle vehicle) {

        Vehicle findVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("차량 없음"));

        findVehicle.setCarNumber(vehicle.getCarNumber());

        return vehicleRepository.save(findVehicle);
    }
    // ** 삭제기능 추가 //
    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }}