package cz.cvut.fel.omo.model.device.state;

import lombok.AllArgsConstructor;
import lombok.extern.java.Log;

@Log
public class OnState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        log.info("Device cannot be turned ON, it is already ON");
        return this;
    }

    @Override
    public DeviceState turnOff() {
        log.info("Device turning OFF");
        return new OffState();
    }

    @Override
    public DeviceState breakDevice() {
        log.warning("Device is BROKEN!");
        return new BrokenState();
    }

    @Override
    public DeviceState repair() {
        log.info("Device is not broken, no repair needed");
        return this;
    }

    @Override
    public String getStateName() {
        return "ON";
    }
}