package cz.cvut.fel.omo.model.sensor;

import java.util.Random;

public class RainSensor extends Sensor {

    public RainSensor(long id) {
        super(id, "RainSensor");
    }

    @Override
    public void measureData() {
        Random random = new Random();
        double newRain = random.nextDouble() * 10.0;
        setCurrentValue(Math.round(newRain * 10.0) / 10.0);
    }
}
