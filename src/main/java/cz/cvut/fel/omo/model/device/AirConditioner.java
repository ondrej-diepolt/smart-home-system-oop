package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class AirConditioner extends Device {
    public AirConditioner(int id) {
        super(id, DeviceType.AIR_CONDITIONER);
    }
}
