package com.dashboard.repository;

import com.dashboard.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT SUM(o.totalAmount) FROM Order o")
    Double getTotalRevenue();

    @Query("SELECT COUNT(o) FROM Order o")
    Long getTotalOrders();

    @Query("SELECT o.orderDate, SUM(o.totalAmount) FROM Order o GROUP BY o.orderDate")
    List<Object[]> getRevenueByDate();

    @Query("SELECT o.department.name, SUM(o.totalAmount) FROM Order o GROUP BY o.department.name")
    List<Object[]> getRevenueByDepartment();
}