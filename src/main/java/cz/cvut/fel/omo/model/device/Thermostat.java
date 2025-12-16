package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Represents a Thermostat device.
 */
public class Thermostat extends Device {
    /**
     * Constructs a Thermostat device with the specified id.
     * @param id unique identifier
     */
    public Thermostat(int id) {
        super(id, DeviceType.THERMOSTAT);
    }
}
