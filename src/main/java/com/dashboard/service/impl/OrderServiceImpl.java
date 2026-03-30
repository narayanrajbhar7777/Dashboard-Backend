package com.dashboard.service.impl;

import com.dashboard.entity.Order;
import com.dashboard.repository.OrderRepository;
import com.dashboard.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repo;

    @Override
    public Map<String, Object> getSummary() {
        return Map.of(
                "totalOrders", repo.getTotalOrders(),
                "totalRevenue", repo.getTotalRevenue()
        );
    }

    @Override
    public List<Map<String, Object>> getRevenueByDate() {
        return repo.getRevenueByDate().stream().map(obj -> Map.of(
                "date", obj[0],
                "revenue", obj[1]
        )).toList();
    }

    @Override
    public List<Map<String, Object>> getRevenueByDepartment() {
        return repo.getRevenueByDepartment().stream().map(obj -> Map.of(
                "department", obj[0],
                "revenue", obj[1]
        )).toList();
    }
}
