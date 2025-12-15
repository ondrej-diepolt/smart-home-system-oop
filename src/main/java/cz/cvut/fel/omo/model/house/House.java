package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.service.SmartHomeSystem;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class House {
    private final String address;
    private final List<Floor> floors;
    private final List<Entity> entities;

    public House(String address, SmartHomeSystem smartHomeSystem) {
        this.address = address;
        this.entities = new ArrayList<>();
        this.floors = new ArrayList<>();
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public void removeFloor(Floor floor) {
        floors.remove(floor);
    }

    public void addEntity(Entity entity) {
        entities.add(entity);
    }
    public void removeEntity(Entity entity) {
        entities.remove(entity);
    }

    public List<Device> getAllDevices() {
        List<Device> allDevices = new ArrayList<>();
        for (Floor floor : floors) {
            allDevices.addAll(floor.getAllDevices());
        }
        return allDevices;
    }

    public List<Sensor> getAllSensors() {
        List<Sensor> allSensors = new ArrayList<>();
        for (Floor floor : floors) {
            allSensors.addAll(floor.getAllSensors());
        }
        return allSensors;
    }
}