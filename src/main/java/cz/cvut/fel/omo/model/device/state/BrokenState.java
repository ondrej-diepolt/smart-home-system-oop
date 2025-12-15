package cz.cvut.fel.omo.model.device.state;
import cz.cvut.fel.omo.model.device.Device;
import lombok.extern.java.Log;

@Log
public class BrokenState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        log.warning("Cannot turn ON - device is BROKEN!");
        return this;
    }

    @Override
    public DeviceState turnOff() {
        log.info("Cannot turn OFF - device is BROKEN!");
        return this;
    }

    @Override
    public DeviceState breakDevice() {
        log.info("Device is already BROKEN");
        return this;
    }

    @Override
    public DeviceState repair() {
        // TODO: Adult Check
        log.info("Device has been REPAIRED and is now OFF");
        return new OffState();
    }

    @Override
    public String getStateName() {
        return "BROKEN";
    }

    @Override
    public void use(Device device, double tickHours) {

    }
}
