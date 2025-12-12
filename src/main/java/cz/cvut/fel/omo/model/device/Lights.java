package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class Lights extends Device {
    public Lights(int id) {
        super(id, DeviceType.LIGHTS);
    }
}
