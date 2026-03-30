package com.dashboard.controller;

import com.dashboard.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        return orderService.getSummary();
    }

    @GetMapping("/date-wise")
    public List<Map<String, Object>> getRevenueByDate() {
        return orderService.getRevenueByDate();
    }

    @GetMapping("/department-wise")
    public List<Map<String, Object>> getRevenueByDepartment() {
        return orderService.getRevenueByDepartment();
    }
}