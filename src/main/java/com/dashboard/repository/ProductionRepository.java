package com.dashboard.repository;

import com.dashboard.entity.Production;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductionRepository extends JpaRepository<Production, Long> {

    @Query("SELECT p.productionDate, SUM(p.productionCount) FROM Production p GROUP BY p.productionDate")
    List<Object[]> getProductionByDate();

    @Query("SELECT p.department.name, SUM(p.productionCount) FROM Production p GROUP BY p.department.name")
    List<Object[]> getProductionByDepartment();

    @Query("SELECT SUM(p.productionCount) FROM Production p")
    Integer getTotalProduction();

    @Query("SELECT SUM(p.defectCount) FROM Production p")
    Integer getTotalDefects();
}