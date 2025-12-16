package cz.cvut.fel.omo.model.sensor;

import java.util.Random;

/**
 * Sensor measuring wind speed.
 */
public class WindSensor extends Sensor {

    /**
     * Creates a wind sensor.
     *
     * @param id unique sensor identifier
     */
    public WindSensor(long id) {
        super(id, "WindSensor");
    }

    /**
     * Measures wind speed in a simulated range.
     */
    @Override
    public void measureData() {
        Random random = new Random();
        double newSpeed = 0.0 + (50.0 * random.nextDouble());
        setCurrentValue(Math.round(newSpeed * 10.0) / 10.0);
    }
}
