package com.parking.service;

import com.parking.dao.ParkingSlotDAO;


public class ParkingSlotService {

    ParkingSlotDAO dao = new ParkingSlotDAO();

    public int assignSlot() {
        return dao.getAvailableSlot();
    }

    public void occupy(int slotId) {
        dao.occupySlot(slotId);
    }

    public void free(int slotId) {
        dao.freeSlot(slotId);
    }
}