package com.dashboard.scheduler;

import com.dashboard.entity.Department;
import com.dashboard.entity.Order;
import com.dashboard.repository.DepartmentRepository;
import com.dashboard.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class OrderScheduler {

    private final DepartmentRepository deptRepo;

    private final OrderRepository orderRepo;

    private final Random random = new Random();

    @Scheduled(fixedRate = 5 * 60 * 1000)
    public void generateOrders() {

        System.err.println("CALLING ORDER SCHEDULAR IN EVERY 1 MIN FOR TESTING....");

        List<Department> departments = deptRepo.findAll();

        if (departments.isEmpty()) return;

        for (Department dept : departments) {
            Order order = new Order();
            order.setDepartment(dept);
            order.setOrderName("Order-" + random.nextInt(1000));
            order.setTotalAmount(5000 + random.nextDouble() * 10000);
            order.setOrderDate(LocalDate.now());

            orderRepo.save(order);
        }

        System.out.println("New Orders Generated!");
    }
}