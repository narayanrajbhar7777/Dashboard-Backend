package com.dashboard.scheduler;

import com.dashboard.entity.Department;
import com.dashboard.entity.Production;
import com.dashboard.repository.DepartmentRepository;
import com.dashboard.repository.ProductionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class ProductionScheduler {

    private final DepartmentRepository deptRepo;

    private final ProductionRepository prodRepo;

    private final Random random = new Random();

    @Scheduled(fixedRate = 5 * 60 * 1000)
    public void generateProductionData() {

        System.err.println("CALLING SCHEDULAR IN EVERY 1 MIN FOR TESTING....");

        List<Department> departments = deptRepo.findAll();

        if (departments.isEmpty()) {
            Department d1 = new Department();
            d1.setName("Cutting");
            Department d2 = new Department();
            d2.setName("Polishing");
            Department d3 = new Department();
            d3.setName("Grading");
            Department d4 = new Department();
            d4.setName("Packaging");
            deptRepo.saveAll(List.of(d1, d2, d3, d4));
        }

        departments = deptRepo.findAll();

        for (Department dept : departments) {
            Production p = new Production();
            p.setDepartment(dept);
            p.setProductionCount(50 + random.nextInt(100));
            p.setDefectCount(random.nextInt(10));
            p.setProductionDate(LocalDate.now());
            prodRepo.save(p);
        }

        System.err.println("Production Data Generated!");
    }
}