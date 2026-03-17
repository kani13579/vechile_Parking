package com.parking.model;

public class parkingSlot {
    private int slotId;
    private boolean isOccupied;

    public parkingSlot(int slotId, boolean isOccupied) {
        this.slotId = slotId;
        this.isOccupied = isOccupied;
    }
}