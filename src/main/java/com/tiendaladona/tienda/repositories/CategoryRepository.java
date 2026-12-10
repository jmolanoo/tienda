package com.tiendaladona.tienda.repositories;

import com.tiendaladona.tienda.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}