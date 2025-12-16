package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


/**
 * Represents a Floor inside a house, containing multiple rooms.
 * Implements the Visitable interface for the Visitor pattern.
 */
@Getter
@Setter
public class Floor implements Visitable {
    /**
     * The floor number.
     */
    private final int number;
    /**
     * List of rooms on this floor.
     */
    private final List<Room> rooms;

    /**
     * Constructs a Floor with the given floor number.
     *
     * @param number the floor number
     */
    public Floor(int number) {
        this.number = number;
        this.rooms = new ArrayList<>();
    }

    /**
     * Adds a room to this floor.
     *
     * @param room the room to add
     */
    public void addRoom(Room room) {
        rooms.add(room);
    }
    /**
     * Removes a room from this floor.
     *
     * @param room the room to remove
     */
    public void removeRoom(Room room) {
        rooms.remove(room);
    }

    /**
     * Returns a list of all devices present on this floor.
     *
     * @return list of devices
     */
    public List<Device> getAllDevices() {
        List<Device> allDevices = new ArrayList<>();
        for (Room room : rooms) {
            allDevices.addAll(room.getDevices());
        }
        return allDevices;
    }

    /**
     * Returns a list of all sensors present on this floor.
     *
     * @return list of sensors
     */
    public List<Sensor> getAllSensors() {
        List<Sensor> allSensors = new ArrayList<>();
        for (Room room : rooms) {
            allSensors.addAll(room.getSensors());
        }
        return allSensors;
    }

    /**
     * Accepts a visitor, implementing the Visitor pattern.
     * Visits this floor and all its rooms.
     *
     * @param visitor the visitor to accept
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }
}
