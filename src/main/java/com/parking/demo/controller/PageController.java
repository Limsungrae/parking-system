package com.parking.demo.controller;

import com.parking.demo.service.ParkingRecordService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final ParkingRecordService parkingRecordService;

    public PageController(ParkingRecordService parkingRecordService) {
        this.parkingRecordService = parkingRecordService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/parking/current-page")
    public String currentPage(Model model) {

        model.addAttribute("list",
                parkingRecordService.currentCars());

        return "current";
    }
}