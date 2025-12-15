package cz.cvut.fel.omo.model.device.state;
import cz.cvut.fel.omo.model.device.Device;
import lombok.extern.java.Log;

@Log
public class OffState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        log.info("Device turning ON");
        return new OnState();
    }

    @Override
    public DeviceState turnOff() {
        log.info("Device cannot be turned ON, it is already OFF");
        return this;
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
        return "OFF";
    }

    @Override
    public void use(Device device, double tickHours) {

    }
}
