package com.dashboard.service;

import com.dashboard.entity.Order;

import java.util.List;
import java.util.Map;

public interface OrderService {

    Map<String, Object> getSummary();

    List<Map<String, Object>> getRevenueByDate();

    List<Map<String, Object>> getRevenueByDepartment();
}
