package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Represents an Air Conditioner device.
 */
public class AirConditioner extends Device {
    /**
     * Constructs an AirConditioner with the specified id.
     * @param id unique identifier
     */
    public AirConditioner(int id) {
        super(id, DeviceType.AIR_CONDITIONER);
    }
}
