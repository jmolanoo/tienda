package com.tiendaladona.tienda.repositories;

import com.tiendaladona.tienda.models.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    List<ProductVariant> findByStock(int stock);

    List<ProductVariant> findByStockLessThan(int stock);

    List<ProductVariant> findByOfferPriceNotNull();

    Optional<ProductVariant> findByProduct_NameAndSize(String productName, String size);

    List<ProductVariant> findByIdIn(List<Long> ids);

}