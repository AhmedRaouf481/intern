package com.hypercell.orange.mff.intern.repository;

import com.hypercell.orange.mff.intern.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Long> {

}
