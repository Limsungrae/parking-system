package com.parking.demo.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExitResponseDto {

    // 주차 기록 ID
    private Long parkingId;

    // 차량 번호
    private String carNumber;

    // 주차 시간 (분)
    private long parkingMinutes;

    // 최종 요금
    private long fee;
}