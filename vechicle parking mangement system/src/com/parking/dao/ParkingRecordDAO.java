package com.parking.dao;

import java.sql.*;

public class ParkingRecordDAO {

    public void parkVehicle(int vehicleId, int slotId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO parking_record(vehicle_id, slot_id) VALUES (?, ?)"
            );
            ps.setInt(1, vehicleId);
            ps.setInt(2, slotId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int exitVehicle(int vehicleId) {
        int slotId = -1;
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT slot_id FROM parking_record WHERE vehicle_id=? AND exit_time IS NULL"
            );
            ps.setInt(1, vehicleId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                slotId = rs.getInt("slot_id");
            }

            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE parking_record SET exit_time = CURRENT_TIMESTAMP WHERE vehicle_id=?"
            );
            ps2.setInt(1, vehicleId);
            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return slotId;
    }
}