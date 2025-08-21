package com.hypercell.orange.mff.intern.controllers;

import com.hypercell.orange.mff.intern.domain.Order;
import com.hypercell.orange.mff.intern.domain.dto.OrderStatusUpdateDTO;
import com.hypercell.orange.mff.intern.exception.ValidationException;
import com.hypercell.orange.mff.intern.services.api.OrderServiceAPI;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderServiceAPI orderServiceApi;


    @PostMapping
    public ResponseEntity<Order> addOrder(@RequestBody Order order) throws ValidationException {
         orderServiceApi.addOrder(order);
         return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<Order>> showOrders() {
        return ResponseEntity.ok(orderServiceApi.getOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order order = orderServiceApi.getOrder(id);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order);
    }

    @PutMapping("/status")
    public ResponseEntity<Order> updateOrderStatus(@RequestBody OrderStatusUpdateDTO orderStatusUpdateDTO) {
        Order order = orderServiceApi.updateStatus(orderStatusUpdateDTO);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order);
    }
}
