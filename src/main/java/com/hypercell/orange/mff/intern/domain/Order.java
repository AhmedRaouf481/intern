package com.hypercell.orange.mff.intern.domain;

import com.hypercell.orange.mff.intern.domain.converter.OrderStatusConverter;
import com.hypercell.orange.mff.intern.domain.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;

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
    @Convert(converter = OrderStatusConverter.class)
    private OrderStatus status = OrderStatus.PENDING;

    @JoinColumn(name = "user_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private User user;

}
