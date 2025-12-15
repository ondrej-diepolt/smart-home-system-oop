package cz.cvut.fel.omo.exceptions;

import cz.cvut.fel.omo.model.sensor.factory.SensorType;

public class UnknownSensorTypeException extends RuntimeException {

    public UnknownSensorTypeException(SensorType type) {
        super("Unknown sensor type: " + type);
    }

}
