package com.parking.ui;

import java.util.Scanner;
import com.parking.service.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleService vs = new VehicleService();
        ParkingSlotService ss = new ParkingSlotService();
        ParkingService ps = new ParkingService();

        while (true) {
            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Exit App");
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1:
                    System.out.print("Enter vehicle number: ");
                    String num = sc.nextLine();

                    System.out.print("Enter type: ");
                    String type = sc.nextLine();

                    int vehicleId = vs.registerVehicle(num, type);
                    int slot = ss.assignSlot();

                    if (slot == -1) {
                        System.out.println("No slots available!");
                    } else {
                        ss.occupy(slot);
                        ps.park(vehicleId, slot);
                        System.out.println("Parked at slot: " + slot);
                    }
                    break;

                case 2:
                    System.out.print("Enter vehicle ID: ");
                    int id = sc.nextInt();

                    int freedSlot = ps.exit(id);
                    if (freedSlot != -1) {
                        ss.free(freedSlot);
                        System.out.println("Vehicle exited. Slot freed: " + freedSlot);
                    } else {
                        System.out.println("Vehicle not found!");
                    }
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}