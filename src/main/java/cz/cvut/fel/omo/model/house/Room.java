package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
@Getter
public class Room implements Visitable {

    @Getter
    private final List<Device> devices;
    private final String name;
    @Getter
    private final List<Sensor> sensors;
    @Getter
    @Setter
    private List<SportEquipment> sportsEquipment;
    @Getter
    @Setter
    private List<Entity> livingEntities;

    public Room(String name) {
        this.name = name;
        this.devices = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.livingEntities = new ArrayList<>();
        this.sportsEquipment = new ArrayList<>();
    }

    public void addDevice(Device device) {
        if (device == null) {
            log.warning("Attempt to add null device");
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

    public void removeDevice(Device device) {
        if (devices.remove(device)) {
            device.setRoom(null);
        }
    }

    public void addSensor(Sensor sensor) {
        if (!sensors.contains(sensor)) {
            sensors.add(sensor);
            // TODO: sensor.setRoom(this) až bude Sensor třída
        }
    }

    public void removeSensor(Sensor sensor) {
        sensors.remove(sensor);
        // TODO: sensor.setRoom(null)
    }

    public void addSportEquipment(SportEquipment sportEquipment) {
        if (!sportsEquipment.contains(sportEquipment)) {
            sportsEquipment.add(sportEquipment);
        }
    }

    public void removeSportEquipment(SportEquipment sportEquipment) {
        sportsEquipment.remove(sportEquipment);
    }

    public void addLivingEntity(Entity entity) {
        if (entity != null && !livingEntities.contains(entity)) {
            livingEntities.add(entity);
        }
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        if (sportsEquipment != null) sportsEquipment.forEach(sport -> sport.accept(visitor));
        if (livingEntities != null) livingEntities.forEach(living -> living.accept(visitor));
        if (devices != null) devices.forEach(device -> device.accept(visitor));
    }

}
