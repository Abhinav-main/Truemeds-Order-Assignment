package org.example;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@Getter
public class OrderAssignmentService {
    private PriorityQueue<Order> pendingOrders;
    private List<Doctor> doctors;
    private static final int ORDER_PROCESSING_TIME = 15;

    private OrderAssignmentService(List<Doctor> doctors) {
        this.pendingOrders = new PriorityQueue<>();
        this.doctors = new ArrayList<>();
    }

    public void addOrder(Order order){
        if(order != null && order.getOrderStatus() == OrderStatus.CREATED){
            pendingOrders.add(order);
            System.out.println("Order has been created");
        }
        else System.out.println("Order can not be created");
    }

    public void assignOrders(){
        System.out.println("Assigning orders");
        while(!pendingOrders.isEmpty()){
            Order currentOrder = pendingOrders.peek();
            boolean orderAssigned = false;
            for(Doctor doctor : doctors){
                LocalDateTime now = LocalDateTime.now();
                LocalDateTime availableSlot = doctor.findEarliestAvailableSlot(now);

                if(availableSlot != null){
                    if(doctor.assignOrder(currentOrder, availableSlot)){
                        pendingOrders.poll();
                        System.out.println("Order has been assigned");
                        orderAssigned = true;
                        break;
                    }
                }
            }
            if(!orderAssigned){
                System.out.println("No Doctor Available");
            }
        }
    }




}
