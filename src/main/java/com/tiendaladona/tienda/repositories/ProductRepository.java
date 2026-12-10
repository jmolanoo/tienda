package com.tiendaladona.tienda.repositories;

import com.tiendaladona.tienda.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByCategory_Id(Long categoryId);
    List<Product> findByCategoryIdAndIdNot(Long categoryId, Long excludeId);
    List<Product> findDistinctByCategoryIdInAndIdNotIn(List<Long> categoryIds, List<Long> excludeIds);
}