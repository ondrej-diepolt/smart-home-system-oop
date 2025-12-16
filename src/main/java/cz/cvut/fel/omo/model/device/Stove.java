package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

/**
 * Represents a Stove device.
 */
public class Stove extends Device {
    /**
     * Constructs a Stove device with the specified id.
     * @param id unique identifier
     */
    public Stove(int id) {
        super(id, DeviceType.STOVE);
    }
}
