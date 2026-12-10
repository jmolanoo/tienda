package com.tiendaladona.tienda.repositories;

import com.tiendaladona.tienda.models.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
}