package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Represents a Lights device.
 */
public class Lights extends Device {
    /**
     * Constructs a Lights device with the specified id.
     * @param id unique identifier
     */
    public Lights(int id) {
        super(id, DeviceType.LIGHTS);
    }
}
