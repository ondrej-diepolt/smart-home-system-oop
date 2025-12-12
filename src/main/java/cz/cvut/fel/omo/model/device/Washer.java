package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class Washer extends Device {
    public Washer(int id) {
        super(id, DeviceType.WASHER);
    }
}
