package com.airtribe.parkingSpot.entity;

import com.airtribe.parkingSpot.enums.VehicleType;

public abstract class Vehicle {

    private final String registrationNumber;


    private final VehicleType vehicleType;

    /**
     * Constr.
     *
     * @param registrationNumber
     * @param vehicleType
     */
    protected Vehicle(String registrationNumber, VehicleType vehicleType) {

        if (registrationNumber == null ||
                registrationNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Registration number cannot be empty");
        }

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
