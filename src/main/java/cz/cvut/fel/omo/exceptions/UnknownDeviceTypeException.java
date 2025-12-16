package cz.cvut.fel.omo.exceptions;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
/**
 * Runtime exception thrown when an unknown or unsupported {@link DeviceType}
 * is encountered during device creation or processing.
 */
public class UnknownDeviceTypeException extends RuntimeException {
    /**
     * Creates a new {@code UnknownDeviceTypeException} for the given device type.
     *
     * @param type the unknown or unsupported device type
     */
    public UnknownDeviceTypeException(DeviceType type) {
        super("Unknown device type: " + type);
    }

}
