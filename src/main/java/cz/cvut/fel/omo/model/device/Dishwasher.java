package cz.cvut.fel.omo.model.device;


import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Represents a Dishwasher device.
 */
public class Dishwasher extends Device {
    /**
     * Constructs a Dishwasher with the specified id.
     * @param id unique identifier
     */
    public Dishwasher(int id) {
        super(id, DeviceType.DISHWASHER);
    }
}
