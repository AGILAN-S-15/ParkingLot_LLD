package builder;

import enums.VehicleSize;
import java.util.ArrayList;
import java.util.List;
import model.ParkingFloor;
import service.ParkingLotSystem;

public class ParkingLotBuilder {

    private final List<ParkingFloor> floors = new ArrayList<>();
    private ParkingFloor currentFloor;

    public ParkingLotBuilder addFloor(int floorNumber) {
        currentFloor = new ParkingFloor(floorNumber);
        floors.add(currentFloor);
        return this;
    }

    public ParkingLotBuilder addSpot(VehicleSize size, String spotId) {
        if (currentFloor == null) {
            throw new IllegalStateException("Call addFloor() before addSpot()");
        }
        currentFloor.addSpot(size, spotId);
        return this;
    }

    public List<ParkingFloor> build() {
        return new ArrayList<>(floors);
    }

    public void buildAndAddTo(ParkingLotSystem system) {
        build().forEach(system::addFloor);
    }
}

