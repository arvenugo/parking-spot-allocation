package com.airtribe.parkingSpot.interfaces;

import com.airtribe.parkingSpot.entity.Vehicle;

public interface VehicleRepository {

    boolean exists(String registration);

    void save(Vehicle vehicle);

    void remove(String registration);
}
