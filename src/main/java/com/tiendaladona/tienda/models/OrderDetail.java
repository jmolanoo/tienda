package com.tiendaladona.tienda.models;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "order_detail_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "id_variante")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private ProductVariant productVariant;

    @Column(name = "amount")
    private Integer amount;

    @Column(name = "unit_price")
    private Double unitPrice;

    @Column(name = "subtotal")
    private Double subtotal;
}