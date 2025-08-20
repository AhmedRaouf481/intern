package com.hypercell.orange.mff.intern.domain;

import com.hypercell.orange.mff.intern.domain.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "product_name")
    private String productName;
//    @Column(name = "price")
//    private Double price;
    @Column(name = "qty")
    private Integer quantity;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private OrderStatus status =  OrderStatus.PENDING;

    @Column(name = "user_id")
    private Long userId;

}
