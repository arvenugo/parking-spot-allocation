package com.airtribe.parkingSpot.repository;

import com.airtribe.parkingSpot.entity.Vehicle;
import com.airtribe.parkingSpot.interfaces.VehicleRepository;

import java.util.concurrent.ConcurrentHashMap;

public class VehicleRepositoryInMemory implements VehicleRepository {

    private final ConcurrentHashMap<String, Vehicle> vehicles = new ConcurrentHashMap<>();


    @Override
    public boolean exists(String reg) {

        return vehicles.containsKey(reg);
    }


    @Override
    public void save(Vehicle vehicle) {

        vehicles.put(
                vehicle.getRegistrationNumber(),
                vehicle);
    }


    @Override
    public void remove(String reg) {

        vehicles.remove(reg);
    }
}
