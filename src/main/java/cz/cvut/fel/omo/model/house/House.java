package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.service.SmartHomeSystem;

import java.util.List;

public class House {
    private String address;
    private List<Floor> floors;
    private SmartHomeSystem smartHomeSystem;

    public House(String address, List<Floor> floors, SmartHomeSystem smartHomeSystem) {
        this.address = address;
        this.floors = floors;
        this.smartHomeSystem = smartHomeSystem;
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public void removeFloor(Floor floor) {
        floors.remove(floor);
    }
}
