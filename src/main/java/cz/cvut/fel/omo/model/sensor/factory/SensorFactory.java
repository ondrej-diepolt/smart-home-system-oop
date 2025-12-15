package cz.cvut.fel.omo.model.sensor.factory;

import cz.cvut.fel.omo.exceptions.UnknownSensorTypeException;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.sensor.RainSensor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.sensor.TemperatureSensor;
import cz.cvut.fel.omo.model.sensor.WindSensor;

public class SensorFactory {
    private static int idCounter = 0;

    private SensorFactory() {}

    public static Sensor createSensor(SensorType type) {
        int id = idCounter++;

        return switch (type) {
            case RAIN -> new RainSensor(id);
            case TEMPERATURE -> new TemperatureSensor(id);
            case WIND -> new WindSensor(id);
            default -> throw new UnknownSensorTypeException(type);
        };
    }

    public static Sensor createDevice(SensorType type, Room room) {
        Sensor sensor = createSensor(type);
        sensor.moveToRoom(room);
        return sensor;
    }

    public static void resetCounter() {
        idCounter = 0;
    }

    public static int getCreatedCount() {
        return idCounter;
    }
}
