package strategy.parking;

import java.util.List;
import model.ParkingFloor;
import model.ParkingSpot;
import model.Vehicle;


public interface ParkingStrategy {

    
    ParkingSpot findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}

