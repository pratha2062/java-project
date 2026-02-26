package com.codeWithProjects.ecom.repository;


import com.codeWithProjects.ecom.Model.Order;
import com.codeWithProjects.ecom.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}