package cz.cvut.fel.omo.exceptions;

import cz.cvut.fel.omo.model.sensor.factory.SensorType;
/**
 * Runtime exception thrown when an unknown or unsupported {@link SensorType}
 * is encountered during sensor creation or processing.
 */
public class UnknownSensorTypeException extends RuntimeException {
    /**
     * Creates a new {@code UnknownSensorTypeException} for the given sensor type.
     *
     * @param type the unknown or unsupported sensor type
     */
    public UnknownSensorTypeException(SensorType type) {
        super("Unknown sensor type: " + type);
    }

}
