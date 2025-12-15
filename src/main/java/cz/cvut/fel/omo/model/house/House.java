package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class House implements Visitable {
    private final String address;
    private final List<Floor> floors;
    private final List<Entity> entities;
    private SportEquipmentPool sportEquipmentPool;

    public House(String address) {
        this.address = address;
        this.entities = new ArrayList<>();
        this.floors = new ArrayList<>();
        this.sportEquipmentPool = new SportEquipmentPool();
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

    public List<Room> getAllRooms() {
        List<Room> allRooms = new ArrayList<>();
        for(Floor floor : floors){
            allRooms.addAll(floor.getRooms());
        }
        return allRooms;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        for (Floor floor : floors) {
            floor.accept(visitor);
        }
    }
}