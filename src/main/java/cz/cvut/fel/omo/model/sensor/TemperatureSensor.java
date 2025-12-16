package cz.cvut.fel.omo.model.sensor;

import java.util.Random;

public class TemperatureSensor extends Sensor {

    public TemperatureSensor(long id) {
        super(id, "TemperatureSensor");
    }

    @Override
    public void measureData() {
        Random random = new Random();
        double temperature = 15.0 + (25.0 * random.nextDouble());
        setCurrentValue(Math.round(temperature * 10.0) / 10.0);
    }
}
