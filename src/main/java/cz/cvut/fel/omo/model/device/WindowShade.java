package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class WindowShade extends Device {
    public WindowShade(int id) {
        super(id, DeviceType.WINDOW_SHADE);
    }
}
