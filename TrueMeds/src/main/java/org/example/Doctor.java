package org.example;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.TreeMap;


@Getter
@Setter
public class Doctor {
    private String doctorId;
    private LocalDateTime shiftStartTime;
    private LocalDateTime shiftEndTime;
    private TreeMap<LocalDateTime, Order> assignedSot;
    private static final int SLOT_DURATION = 15;

    public Doctor(String doctorId, LocalDateTime shiftStartTime, LocalDateTime shiftEndTime){
        this.doctorId = doctorId;
        this.shiftStartTime = shiftStartTime;
        this.shiftEndTime = shiftEndTime;
        this.assignedSot = new TreeMap<>();
    }

    public LocalDateTime findEarliestAvailableSlot(LocalDateTime afterTime){
        LocalDateTime searchStartTime = afterTime.isBefore(LocalDateTime.now()) ? LocalDateTime.now().plusMinutes(1) : afterTime;
        int minute = searchStartTime.getMinute();
        searchStartTime = searchStartTime.plusMinutes(SLOT_DURATION).withSecond(0).withNano(0);
        if(searchStartTime.isBefore(shiftStartTime)){
            searchStartTime = shiftStartTime;
        }
        LocalDateTime currentSlot = searchStartTime;
        while(currentSlot.plusMinutes(SLOT_DURATION).isBefore(shiftEndTime)
        || currentSlot.plusMinutes(SLOT_DURATION).isEqual(shiftEndTime)){
            LocalDateTime slotEnd = currentSlot.plusMinutes(SLOT_DURATION);
            boolean isSlotFree = true;
            for(LocalDateTime existingSlotStart : assignedSot.keySet()){
                LocalDateTime existingSlotEnd = existingSlotStart.plusMinutes(SLOT_DURATION);
                if(currentSlot.isBefore(existingSlotEnd) && slotEnd.isAfter(existingSlotStart)){
                    isSlotFree = false;
                    break;
                }
            }
            if(isSlotFree){
                return  currentSlot;
            }
            currentSlot = currentSlot.plusMinutes(SLOT_DURATION);
        }
        return null; //no available slot
    }

    public boolean assignOrder(Order order, LocalDateTime slotTime) {
        if (assignedSot.containsKey(slotTime)) {
            return false;
        }
        if (slotTime.isBefore(shiftStartTime) || slotTime.plusMinutes(SLOT_DURATION).isAfter(shiftEndTime)) {
            return false;
        }
        assignedSot.put(slotTime, order);
        order.setOrderStatus(OrderStatus.ASSIGNED);
        return true;
    }
}
