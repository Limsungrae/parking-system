package com.parking.demo.repository;

import com.parking.demo.entity.ParkingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkingRecordRepository
        extends JpaRepository<ParkingRecord, Long> {

    // 상태로 조회
    List<ParkingRecord> findByStatus(String status);
}