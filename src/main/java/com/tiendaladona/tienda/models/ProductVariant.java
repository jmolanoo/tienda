package com.tiendaladona.tienda.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_variants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "variant_id")
    private Long id;

    @Column(name = "size")
    private String size;

    @Column(name = "price")
    private Double price;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "offer_price")
    private Double offerPrice;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Product product;

}