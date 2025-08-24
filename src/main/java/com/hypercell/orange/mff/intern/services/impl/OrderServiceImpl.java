package com.hypercell.orange.mff.intern.services.impl;

import com.hypercell.orange.mff.intern.domain.Order;
import com.hypercell.orange.mff.intern.domain.User;
import com.hypercell.orange.mff.intern.domain.dto.OrderStatusUpdateDTO;
import com.hypercell.orange.mff.intern.exception.ErrorCode;
import com.hypercell.orange.mff.intern.exception.ValidationException;
import com.hypercell.orange.mff.intern.repository.OrderRepo;
import com.hypercell.orange.mff.intern.repository.UserRepo;
import com.hypercell.orange.mff.intern.services.api.OrderServiceAPI;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderServiceAPI {
    private final OrderRepo orderRepo;
    private final UserRepo userRepo;

    @Override
    public Order getOrder(Long id) {
        return orderRepo.findById(id).get();
    }

    @Override
    public List<Order> getOrders() {
        return List.of();
    }

    @Override
    public void addOrder(Order order) throws ValidationException {
        if (order.getQuantity() < 1) {
            throw new ValidationException(ErrorCode.QUANTITY_INVALID, "Quantity must be greater than 1");
        }
        if (order.getQuantity() >= 10) {
            throw new ValidationException(ErrorCode.QUANTITY_INVALID, "Quantity must not be greater than 10");
        }
        if (!userRepo.existsById(order.getUser().getId())) {
            throw new ValidationException(ErrorCode.USER_NOT_FOUND);
        }
        User user = userRepo.findByUsername("mehanna").get();
        order.setUser(user);
        orderRepo.save(order);
    }

    @Override
    public void deleteOrder(String username) {

    }

    @Override
    public void updateOrder(Order order) {

    }

    @Override
    public Order updateStatus(OrderStatusUpdateDTO orderStatusUpdateDTO) {
        Optional<Order> orderOpt = orderRepo.findById(orderStatusUpdateDTO.getOrderId());
        if (orderOpt.isEmpty()) {
            return null;
        }
        Order order = orderOpt.get();
        order.setStatus(orderStatusUpdateDTO.getStatus());
        return orderRepo.save(order);
    }
}
