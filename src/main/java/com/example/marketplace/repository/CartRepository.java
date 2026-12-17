package com.example.marketplace.repository;

import com.example.marketplace.model.Cart;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Cart findByUserIdAndProductId(int userId, int productId);
    List<Cart> findByUserId(int userId);

    @Transactional
    void deleteByUserId(int userId);
}