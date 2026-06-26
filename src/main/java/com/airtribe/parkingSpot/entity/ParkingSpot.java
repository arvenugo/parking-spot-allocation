package com.airtribe.parkingSpot.entity;

import com.airtribe.parkingSpot.enums.SpotStatus;
import com.airtribe.parkingSpot.enums.SpotType;

import java.util.concurrent.locks.ReentrantLock;

public class ParkingSpot {

    private final String id;

    private final SpotType spotType;

    private volatile SpotStatus status;

    private final ReentrantLock lock =
            new ReentrantLock();

    public ParkingSpot(String id, SpotType spotType) {

        this.id = id;
        this.spotType = spotType;
        this.status = SpotStatus.AVAILABLE;
    }

    public boolean reserve() {

        lock.lock();

        try {

            if (status ==
                    SpotStatus.OCCUPIED) {

                return false;
            }

            status = SpotStatus.OCCUPIED;

            return true;

        } finally {
            lock.unlock();
        }
    }

    public void release() {

        lock.lock();

        try {
            status = SpotStatus.AVAILABLE;
        } finally {
            lock.unlock();
        }
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public SpotStatus getStatus() {
        return status;
    }
}
