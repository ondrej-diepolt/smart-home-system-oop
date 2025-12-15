package cz.cvut.fel.omo.model.device.state;
import cz.cvut.fel.omo.model.device.Device;

public class BrokenState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        //System.out.println("Cannot turn ON - device is BROKEN!");
        return this;
    }

    @Override
    public DeviceState turnOff() {
        //System.out.println("Cannot turn OFF - device is BROKEN!");
        return this;
    }

    @Override
    public DeviceState breakDevice() {
        //System.out.println("Device is already BROKEN");
        return this;
    }

    @Override
    public DeviceState repair() {
        // TODO: Adult Check
        //System.out.println("Device has been REPAIRED and is now OFF");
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
