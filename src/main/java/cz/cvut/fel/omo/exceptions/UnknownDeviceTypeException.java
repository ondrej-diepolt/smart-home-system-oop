package cz.cvut.fel.omo.exceptions;

import cz.cvut.fel.omo.model.device.factory.DeviceType;

public class UnknownDeviceTypeException extends RuntimeException {

    public UnknownDeviceTypeException(DeviceType type) {
        super("Unknown device type: " + type);
    }

}
