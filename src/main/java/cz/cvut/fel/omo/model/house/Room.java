package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.Sensor;
import cz.cvut.fel.omo.model.device.Device;

import java.util.List;

public class Room {
    private List<Device> devices;
    private String name;
    private List<Sensor> sensors;

    public Room(List<Device> devices, List<Sensor> sensors, String name) {
        this.devices = devices;
        this.sensors = sensors;
    }

    public void addDevice(Device deviceToAdd) {
        this.devices.add(deviceToAdd);
    }

    public void addSensor(Sensor sensorToAdd) {
        this.sensors.add(sensorToAdd);
    }

    public void removeDevice(Device deviceToRemove) {
        this.devices.remove(deviceToRemove);
    }

    public void removeSensor(Sensor sensorToRemove) {
        this.sensors.remove(sensorToRemove);
    }

}
