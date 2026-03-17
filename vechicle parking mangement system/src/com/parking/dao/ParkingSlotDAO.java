package com.parking.dao;

import java.sql.*;

public class ParkingSlotDAO {

    public int getAvailableSlot() {
        int slot = -1;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT slot_id FROM parking_slot WHERE is_occupied = false LIMIT 1"
            );

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                slot = rs.getInt("slot_id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return slot;
    }

    public void occupySlot(int slotId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE parking_slot SET is_occupied = true WHERE slot_id = ?"
            );
            ps.setInt(1, slotId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void freeSlot(int slotId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE parking_slot SET is_occupied = false WHERE slot_id = ?"
            );
            ps.setInt(1, slotId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}