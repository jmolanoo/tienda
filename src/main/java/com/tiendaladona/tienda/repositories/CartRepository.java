package com.tiendaladona.tienda.repositories;

import com.tiendaladona.tienda.models.Cart;
import com.tiendaladona.tienda.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
    
}