package com.airtribe.parkingSpot.strategy;

import com.airtribe.parkingSpot.entity.ParkingSpot;
import com.airtribe.parkingSpot.entity.Vehicle;
import com.airtribe.parkingSpot.enums.SpotType;
import com.airtribe.parkingSpot.exception.ParkingException;
import com.airtribe.parkingSpot.exception.ParkingLotFullException;
import com.airtribe.parkingSpot.interfaces.SpotAllocationStrategy;

import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

public class FastSpotAllocationStrategy implements SpotAllocationStrategy {

    private final Map<SpotType, ConcurrentLinkedQueue<ParkingSpot>> availableSpots;

    public FastSpotAllocationStrategy(Map<SpotType, ConcurrentLinkedQueue<ParkingSpot>> availableSpots) {

        this.availableSpots = availableSpots;
    }

    @Override
    public ParkingSpot allocateSpot(Vehicle vehicle) throws ParkingException {

        SpotType required =
                getRequired(vehicle);

        ConcurrentLinkedQueue<ParkingSpot>
                queue =
                availableSpots.get(required);

        ParkingSpot spot =
                queue.poll();

        if(spot == null) {

            throw new ParkingLotFullException(
                    "No spot available");
        }

        spot.reserve();

        return spot;
    }

    private SpotType getRequired(
            Vehicle vehicle) {

        return switch (
                vehicle.getVehicleType()) {

            case MOTORCYCLE ->
                    SpotType.SMALL;

            case CAR ->
                    SpotType.MEDIUM;

            case BUS ->
                    SpotType.LARGE;
        };
    }
}
