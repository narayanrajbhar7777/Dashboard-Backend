package com.dashboard.service;

import java.util.List;
import java.util.Map;

public interface ProductionService {

    List<Map<String, Object>> getProductionByDate();

    List<Map<String, Object>> getProductionByDepartment();

    Map<String, Object> getSummary();
}
