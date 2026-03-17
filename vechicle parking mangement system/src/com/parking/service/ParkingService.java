package com.parking.service;

import com.parking.dao.ParkingRecordDAO;


public class ParkingService {

    ParkingRecordDAO dao = new ParkingRecordDAO();

    public void park(int vehicleId, int slotId) {
        dao.parkVehicle(vehicleId, slotId);
    }

    public int exit(int vehicleId) {
        return dao.exitVehicle(vehicleId);
    }
}