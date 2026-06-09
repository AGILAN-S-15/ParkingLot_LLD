package model;

import java.util.UUID;


public class ParkingTicket {

    private final String ticketId;
    private final Vehicle parkedVehicle;
    private final ParkingSpot assignedSpot;
    private final long startTimeStamp;
    private long endTimeStamp;

    public ParkingTicket(Vehicle vehicle, ParkingSpot spot) {
        this.parkedVehicle = vehicle;
        this.assignedSpot = spot;
        this.ticketId = UUID.randomUUID().toString();
        this.startTimeStamp = System.currentTimeMillis();
    }

    public String getTicketId() {
        return ticketId;
    }

    public ParkingSpot getAssignedSpot() {
        return assignedSpot;
    }

    public double getDurationInHours() {
        long endTime = (endTimeStamp == 0) ? System.currentTimeMillis() : endTimeStamp;
        return (double) (endTime - startTimeStamp) / (1000 * 60 * 60);
    }

    
    public void setEndTimeStamp() {
        endTimeStamp = System.currentTimeMillis();
    }
}
