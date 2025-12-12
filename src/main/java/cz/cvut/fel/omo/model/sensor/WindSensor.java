package cz.cvut.fel.omo.model.sensor;

import java.util.Random;

public class WindSensor extends Sensor {

    public WindSensor(long id) {
        super(id, "WindSensor");
    }

    @Override
    public void measureData() {
        Random random = new Random();
        double newSpeed = 0.0 + (50.0 * random.nextDouble());
        setCurrentValue(Math.round(newSpeed * 10.0) / 10.0);
    }
}
