package com.codeWithProjects.ecom.repository;


import com.codeWithProjects.ecom.Model.CartItem;  // Match your actual package
import com.codeWithProjects.ecom.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(User user);
    void deleteByUser(User user);
}