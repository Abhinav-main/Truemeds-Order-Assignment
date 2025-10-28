package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Order implements Comparable<Order> {

    private String orderId;
    private int orderPriority;
    private double orderValue;
    private OrderStatus orderStatus;

    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.orderPriority, other.orderPriority);
    }
}