package cz.cvut.fel.omo.model.events;

import cz.cvut.fel.omo.model.device.Device;
import lombok.Getter;

@Getter
public class DeviceEvent extends Event {
    private final Device device;

    public DeviceEvent(String message, EventSeverity severity, Device device) {
        super(message, severity);
        this.device = device;
    }

    @Override
    protected String getEventType() {
        return "DEVICE_EVENT";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s - Device: %s (at %s)",
                getSeverity(), getEventType(), getMessage(),
                device.getName(), getTimestamp());
    }
}