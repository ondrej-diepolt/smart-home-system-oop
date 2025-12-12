package cz.cvut.fel.omo.model.device;


import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class Dishwasher extends Device {
    public Dishwasher(int id) {
        super(id, DeviceType.DISHWASHER);
    }
}
