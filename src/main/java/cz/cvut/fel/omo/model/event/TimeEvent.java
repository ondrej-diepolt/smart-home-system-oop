package cz.cvut.fel.omo.model.event;

/**
 * Represents an event related to time or temporal changes.
 */
public class TimeEvent extends Event {

    /**
     * Constructs a TimeEvent with specified message and severity.
     *
     * @param message  the event message
     * @param severity the event severity
     */
    public TimeEvent(String message, EventSeverity severity) {
        super(message, severity);
    }

    /**
     * Returns the event type identifier.
     *
     * @return "TIME_EVENT"
     */
    @Override
    protected String getEventType() {
        return "TIME_EVENT";
    }
}
