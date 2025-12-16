package cz.cvut.fel.omo.model.event;

import cz.cvut.fel.omo.model.device.Device;
import lombok.Getter;

/**
 * Represents an event related to a device.
 */
@Getter
public class DeviceEvent extends Event {
    /**
     * The device associated with this event.
     */
    private final Device device;

    /**
     * Constructs a DeviceEvent with message, severity, and the device.
     *
     * @param message  the event message
     * @param severity the event severity
     * @param device   the related device
     */
    public DeviceEvent(String message, EventSeverity severity, Device device) {
        super(message, severity);
        this.device = device;
    }

    /**
     * Returns the event type identifier.
     *
     * @return "DEVICE_EVENT"
     */
    @Override
    protected String getEventType() {
        return "DEVICE_EVENT";
    }

    /**
     * Returns a string representation of the device event.
     *
     * @return formatted string with severity, type, message, device name, and timestamp
     */
    @Override
    public String toString() {
        return String.format("[%s] %s: %s - Device: %s (at %s)",
                getSeverity(), getEventType(), getMessage(),
                device.getName(), getTimestamp());
    }
}