package cz.cvut.fel.omo.model.sensor;

import java.util.Random;

/**
 * Sensor measuring rainfall intensity.
 */
public class RainSensor extends Sensor {

    /**
     * Creates a rain sensor.
     *
     * @param id unique sensor identifier
     */
    public RainSensor(long id) {
        super(id, "RainSensor");
    }

    /**
     * Measures rainfall intensity in a simulated range.
     */
    @Override
    public void measureData() {
        Random random = new Random();
        double newRain = random.nextDouble() * 10.0;
        setCurrentValue(Math.round(newRain * 10.0) / 10.0);
    }
}
