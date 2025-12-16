package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Represents a Window Shade device.
 */
public class WindowShade extends Device {
    /**
     * Constructs a WindowShade device with the specified id.
     * @param id unique identifier
     */
    public WindowShade(int id) {
        super(id, DeviceType.WINDOW_SHADE);
    }
}
