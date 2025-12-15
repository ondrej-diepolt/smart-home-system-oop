package cz.cvut.fel.omo.model.device.state;
import cz.cvut.fel.omo.model.device.Device;

public class OffState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        //System.out.println("Device turning ON");
        return new OnState();
    }

    @Override
    public DeviceState turnOff() {
        //System.out.println("Device cannot be turned ON, it is already OFF");
        return this;
    }

    @Override
    public DeviceState breakDevice() {
        //System.out.println("Device is BROKEN!");
        return new BrokenState();
    }

    @Override
    public DeviceState repair() {
        //System.out.println("Device is not broken, no repair needed");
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
