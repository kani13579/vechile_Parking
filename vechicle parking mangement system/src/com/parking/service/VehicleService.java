package com.parking.service;

import com.parking.dao.VehicleDAO;
import com.parking.model.Vehicle;

public class VehicleService {

    VehicleDAO dao = new VehicleDAO();

    public int registerVehicle(String number, String type) {
        Vehicle v = new Vehicle(number, type);
        return dao.addVehicle(v);
    }
}