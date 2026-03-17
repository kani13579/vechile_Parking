package com.parking.model;

public class Vehicle {
    private int id;
    private String number;
    private String type;

    public Vehicle() {}

    public Vehicle(String number, String type) {
        this.number = number;
        this.type = type;
    }

    public String getNumber() { return number; }
    public String getType() { return type; }
}