package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class Thermostat extends Device {
    public Thermostat(int id) {
        super(id, DeviceType.THERMOSTAT);
    }
}
