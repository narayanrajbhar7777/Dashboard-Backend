package com.dashboard.service.impl;

import com.dashboard.repository.ProductionRepository;
import com.dashboard.service.ProductionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductionServiceImpl implements ProductionService {

    private final ProductionRepository productionRepository;

    @Override
    public List<Map<String, Object>> getProductionByDate() {
        return productionRepository.getProductionByDate().stream().map(obj -> Map.of(
                "date", obj[0],
                "count", obj[1]
        )).toList();
    }

    @Override
    public List<Map<String, Object>> getProductionByDepartment() {
        return productionRepository.getProductionByDepartment().stream().map(obj -> Map.of(

                "department", obj[0],
                "count", obj[1]
        )).toList();
    }

    @Override
    public Map<String, Object> getSummary() {
        return Map.of(
                "totalProduction", productionRepository.getTotalProduction(),
                "totalDefects", productionRepository.getTotalDefects()
        );
    }
}