package com.parking.dao;

import java.sql.*;
import com.parking.model.Vehicle;

public class VehicleDAO {

    public int addVehicle(Vehicle v) {
        int id = -1;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO vehicle(number, type) VALUES (?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, v.getNumber());
            ps.setString(2, v.getType());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) id = rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return id;
    }
}