package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Room inside a floor, containing devices, sensors,
 * sport equipment, and living entities (people/animals).
 * Implements the Visitable interface for the Visitor pattern.
 */
@Getter
@Setter
public class Room implements Visitable {
    /**
     * List of devices located in the room.
     */
    private final List<Device> devices;
    /**
     * Name of the room.
     */
    private final String name;
    /**
     * List of sensors installed in the room.
     */
    private final List<Sensor> sensors;
    /**
     * List of sport equipment available in the room.
     */
    private List<SportEquipment> sportsEquipment;
    /**
     * List of living entities (people or animals) currently in the room.
     */
    private List<Entity> livingEntities;

    /**
     * Constructs a Room with a specified name.
     *
     * @param name the name of the room
     */
    public Room(String name) {
        this.name = name;
        this.devices = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.livingEntities = new ArrayList<>();
        this.sportsEquipment = new ArrayList<>();
    }

    /**
     * Adds a device to the room. If the device was in another room,
     * it is removed from that room first.
     *
     * @param device the device to add
     */
    public void addDevice(Device device) {
        if (device == null) {
            System.out.println("Attempt to add null device");
            return;
        }
        Room oldRoom = device.getRoom();
        if (oldRoom != null && oldRoom != this) {
            oldRoom.devices.remove(device);
        }

        if (!devices.contains(device)) {
            devices.add(device);
            device.setRoom(this);
        }
    }

    /**
     * Removes a device from the room.
     *
     * @param device the device to remove
     */
    public void removeDevice(Device device) {
        if (devices.remove(device)) {
            device.setRoom(null);
        }
    }

    /**
     * Adds a sensor to the room and sets this room as its location.
     *
     * @param sensor the sensor to add
     */
    public void addSensor(Sensor sensor) {
        if (!sensors.contains(sensor)) {
            sensors.add(sensor);
            sensor.setRoom(this);
        }
    }

    /**
     * Removes a sensor from the room and clears its room reference.
     *
     * @param sensor the sensor to remove
     */
    public void removeSensor(Sensor sensor) {
        sensors.remove(sensor);
        sensor.setRoom(null);
    }

    /**
     * Adds sport equipment to the room if not already present.
     *
     * @param sportEquipment the sport equipment to add
     */
    public void addSportEquipment(SportEquipment sportEquipment) {
        if (!sportsEquipment.contains(sportEquipment)) {
            sportsEquipment.add(sportEquipment);
        }
    }

    /**
     * Removes sport equipment from the room.
     *
     * @param sportEquipment the sport equipment to remove
     */
    public void removeSportEquipment(SportEquipment sportEquipment) {
        sportsEquipment.remove(sportEquipment);
    }

    /**
     * Adds a living entity (person or animal) to the room.
     *
     * @param entity the entity to add
     */
    public void addLivingEntity(Entity entity) {
        if (entity != null && !livingEntities.contains(entity)) {
            livingEntities.add(entity);
        }
    }

    /**
     * Accepts a visitor, implementing the Visitor pattern.
     * Visits this room and all contained sport equipment, living entities, and devices.
     *
     * @param visitor the visitor to accept
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        if (sportsEquipment != null) sportsEquipment.forEach(sport -> sport.accept(visitor));
        if (livingEntities != null) livingEntities.forEach(living -> living.accept(visitor));
        if (devices != null) devices.forEach(device -> device.accept(visitor));
    }

}
