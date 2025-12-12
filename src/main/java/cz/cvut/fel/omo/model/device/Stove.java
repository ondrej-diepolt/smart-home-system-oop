package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class Stove extends Device {
    public Stove(int id) {
        super(id, DeviceType.STOVE);
    }
}
