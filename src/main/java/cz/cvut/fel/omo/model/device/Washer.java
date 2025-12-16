package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

/**
 * Represents a Washer device.
 */
public class Washer extends Device {
    /**
     * Constructs a Washer device with the specified id.
     * @param id unique identifier
     */
    public Washer(int id) {
        super(id, DeviceType.WASHER);
    }
}
