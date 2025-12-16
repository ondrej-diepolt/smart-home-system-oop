package cz.cvut.fel.omo.model.sensor;

import java.util.Random;

/**
 * Sensor measuring ambient temperature.
 */
public class TemperatureSensor extends Sensor {

    /**
     * Creates a temperature sensor.
     *
     * @param id unique sensor identifier
     */
    public TemperatureSensor(long id) {
        super(id, "TemperatureSensor");
    }

    /**
     * Measures temperature in a simulated range.
     */
    @Override
    public void measureData() {
        Random random = new Random();
        double temperature = 15.0 + (25.0 * random.nextDouble());
        setCurrentValue(Math.round(temperature * 10.0) / 10.0);
    }
}
