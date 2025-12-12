package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class TV extends Device {
    public TV(int id) {
        super(id, DeviceType.TV);
    }
}
