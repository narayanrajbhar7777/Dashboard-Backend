package com.dashboard.controller;

import com.dashboard.service.ProductionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    private final ProductionService productionService;

    @GetMapping("/date-wise")
    public List<Map<String, Object>> getDateWise() {
        return productionService.getProductionByDate();
    }

    @GetMapping("/department-wise")
    public List<Map<String, Object>> getDepartmentWise() {
        return productionService.getProductionByDepartment();
    }

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        return productionService.getSummary();
    }
}