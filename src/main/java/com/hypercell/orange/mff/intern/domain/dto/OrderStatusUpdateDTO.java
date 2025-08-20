package com.hypercell.orange.mff.intern.domain.dto;

import com.hypercell.orange.mff.intern.domain.enums.OrderStatus;
import lombok.Data;

@Data
public class OrderStatusUpdateDTO {
    private Long orderId;
    private OrderStatus status;
}
