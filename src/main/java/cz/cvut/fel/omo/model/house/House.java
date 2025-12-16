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

/**
 * Represents a House containing floors, entities (people/animals),
 * and a pool of sport equipment.
 * Implements the Visitable interface for the Visitor pattern.
 */
@Getter
@Setter
public class House implements Visitable {
    /**
     * The address of the house.
     */
    private final String address;

    /**
     * List of floors contained in the house.
     */
    private final List<Floor> floors;
    /**
     * List of living entities (people, animals) in the house.
     */
    private final List<Entity> entities;
    /**
     * Pool of sport equipment available in the house.
     */
    private SportEquipmentPool sportEquipmentPool;

    /**
     * Constructs a new House with the specified address.
     *
     * @param address the address of the house
     */
    public House(String address) {
        this.address = address;
        this.entities = new ArrayList<>();
        this.floors = new ArrayList<>();
        this.sportEquipmentPool = new SportEquipmentPool();
    }

    /**
     * Adds a floor to the house.
     *
     * @param floor the floor to add
     */
    public void addFloor(Floor floor) {
        floors.add(floor);
    }
    /**
     * Removes a floor from the house.
     *
     * @param floor the floor to remove
     */
    public void removeFloor(Floor floor) {
        floors.remove(floor);
    }

    /**
     * Adds an entity to the house.
     *
     * @param entity the entity to add
     */
    public void addEntity(Entity entity) {
        entities.add(entity);
    }
    /**
     * Removes an entity from the house.
     *
     * @param entity the entity to remove
     */
    public void removeEntity(Entity entity) {
        entities.remove(entity);
    }

    /**
     * Returns a list of all devices in the house, across all floors.
     *
     * @return list of all devices
     */
    public List<Device> getAllDevices() {
        List<Device> allDevices = new ArrayList<>();
        for (Floor floor : floors) {
            allDevices.addAll(floor.getAllDevices());
        }
        return allDevices;
    }

    /**
     * Returns a list of all sensors in the house, across all floors.
     *
     * @return list of all sensors
     */
    public List<Sensor> getAllSensors() {
        List<Sensor> allSensors = new ArrayList<>();
        for (Floor floor : floors) {
            allSensors.addAll(floor.getAllSensors());
        }
        return allSensors;
    }

    /**
     * Returns a list of all rooms in the house, across all floors.
     *
     * @return list of all rooms
     */
    public List<Room> getAllRooms() {
        List<Room> allRooms = new ArrayList<>();
        for(Floor floor : floors){
            allRooms.addAll(floor.getRooms());
        }
        return allRooms;
    }

    /**
     * Accepts a visitor, implementing the Visitor pattern.
     * Visits this house and all its floors.
     *
     * @param visitor the visitor to accept
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        for (Floor floor : floors) {
            floor.accept(visitor);
        }
    }
}