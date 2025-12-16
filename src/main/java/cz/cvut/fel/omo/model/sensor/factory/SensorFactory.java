package cz.cvut.fel.omo.model.sensor.factory;

import cz.cvut.fel.omo.exceptions.UnknownSensorTypeException;
import cz.cvut.fel.omo.model.sensor.RainSensor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.sensor.TemperatureSensor;
import cz.cvut.fel.omo.model.sensor.WindSensor;

/**
 * Factory class for creating sensor instances.
 * <p>
 * Implements the Factory pattern and provides centralized
 * sensor creation and ID management.
 */
public class SensorFactory {
    /** Counter for generating unique sensor identifiers */
    private static int idCounter = 0;

    private SensorFactory() {}

    /**
     * Creates a sensor of given type.
     *
     * @param type sensor type
     * @return created sensor
     * @throws UnknownSensorTypeException if sensor type is unsupported
     */
    public static Sensor createSensor(SensorType type) {
        int id = idCounter++;

        return switch (type) {
            case RAIN -> new RainSensor(id);
            case TEMPERATURE -> new TemperatureSensor(id);
            case WIND -> new WindSensor(id);
            default -> throw new UnknownSensorTypeException(type);
        };
    }
}
