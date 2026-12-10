package com.tiendaladona.tienda.repositories;

import com.tiendaladona.tienda.models.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tiendaladona.tienda.models.Cart;
import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCart(Cart cart);
}
