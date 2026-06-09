package model;

import enums.VehicleSize;
import java.util.concurrent.atomic.AtomicBoolean;


public class ParkingSpot {

    private final String spotId;
    private final VehicleSize spotSize;
    private final AtomicBoolean isOccupied;
    private Vehicle parkedVehicle;

    public boolean isOccupied() {
        return isOccupied.get();
    }

    public VehicleSize getSpotSize() {
        return spotSize;
    }

    public String getSpotId() {
        return spotId;
    }

    public ParkingSpot(VehicleSize size, String id) {
        this.spotSize = size;
        this.spotId = id;
        this.isOccupied = new AtomicBoolean(false);
    }

    
    public synchronized ParkingTicket parkVehicle(Vehicle vehicle) {
        if (isOccupied.get() || spotSize != vehicle.getVehicleSize())
            return null;
        isOccupied.set(true);
        parkedVehicle = vehicle;
        return new ParkingTicket(vehicle, this);
    }

   
    public void unParkVehicle() {
        isOccupied.set(false);
        parkedVehicle = null;
    }

   
    public boolean canFitVehicle(Vehicle vehicle) {
        return !isOccupied.get() && spotSize == vehicle.getVehicleSize();
    }
}

