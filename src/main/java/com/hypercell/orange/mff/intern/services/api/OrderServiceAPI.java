package com.hypercell.orange.mff.intern.services.api;

import com.hypercell.orange.mff.intern.domain.Order;
import com.hypercell.orange.mff.intern.domain.dto.OrderStatusUpdateDTO;
import com.hypercell.orange.mff.intern.exception.ValidationException;

import java.util.List;

public interface OrderServiceAPI {
    Order getOrder(Long id);
    List<Order> getOrders();
    void addOrder(Order order) throws ValidationException;
    void deleteOrder(String username);
    void updateOrder(Order order);
    Order updateStatus(OrderStatusUpdateDTO orderStatusUpdateDTO);
}
