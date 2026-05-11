package com.parking.demo.controller;

import com.parking.demo.dto.ExitResponseDto;
import com.parking.demo.service.ParkingRecordService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/parking")
public class ParkingWebController {

    private final ParkingRecordService parkingRecordService;

    public ParkingWebController(ParkingRecordService parkingRecordService) {
        this.parkingRecordService = parkingRecordService;
    }

    // 입차 (웹)
    @PostMapping("/enter")
    public String enterWeb(@RequestParam Long vehicleId) {

        parkingRecordService.enter(vehicleId);

        return "redirect:/parking/current-page";
    }

    // 출차 + 요금 페이지
    @PostMapping("/exit")
    public String exitWeb(@RequestParam Long parkingId, Model model) {

        ExitResponseDto result = parkingRecordService.exit(parkingId);

        model.addAttribute("result", result);

        return "exit-result";
    }
}