package com.hypercell.orange.mff.intern.domain.enums;

import lombok.AccessLevel;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public enum OrderStatus {
    PENDING(1),
    SHIPPED(2),
    DELIVERED(3),
    ;

    @Getter(AccessLevel.NONE)
    private static final Map<Integer, OrderStatus> map = new HashMap<>();

    static {
        for (OrderStatus orderStatus : OrderStatus.values()) {
            map.put(orderStatus.id, orderStatus);
        }
    }

    public static OrderStatus get(int id) {
        return map.get(id);
    }

    private final int id;

    OrderStatus(int id) {
        this.id = id;
    }
}
