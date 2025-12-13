package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import lombok.Getter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
@Getter
public class Room {
    @Getter
    private List<Device> devices;
    private String name;
    @Getter
    private List<Sensor> sensors;

    public Room(String name) {
        this.name = name;
        this.devices = new ArrayList<>();
        this.sensors = new ArrayList<>();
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

}
