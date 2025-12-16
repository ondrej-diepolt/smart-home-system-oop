package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Represents a TV device.
 */
public class TV extends Device {
    /**
     * Constructs a TV device with the specified id.
     * @param id unique identifier
     */
    public TV(int id) {
        super(id, DeviceType.TV);
    }
}
