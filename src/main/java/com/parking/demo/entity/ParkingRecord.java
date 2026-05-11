package com.parking.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingRecord {

    // 주차 기록 ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 어떤 차량인지
    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    // 입차 시간
    private LocalDateTime entryTime;

    // 출차 시간
    private LocalDateTime exitTime;

    // 상태
    // PARKED / EXIT
    private String status;
}