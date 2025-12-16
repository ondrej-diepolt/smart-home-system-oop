package cz.cvut.fel.omo.model.event;

import lombok.Getter;
import java.time.LocalDateTime;

/**
 * Abstract base class representing a general event in the system.
 * Contains common properties like message, severity, and timestamp.
 */
@Getter
public abstract class Event {
    /**
     * Description message of the event.
     */
    private final String message;
    /**
     * Severity level of the event.
     */
    private final EventSeverity severity;
    /**
     * Timestamp when the event was created.
     */
    private final LocalDateTime timestamp;

    /**
     * Constructs an Event with specified message and severity.
     * The timestamp is set to the current time.
     *
     * @param message  the event message
     * @param severity the event severity
     */
    public Event(String message, EventSeverity severity) {
        this.message = message;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Returns the type of the event as a string.
     * Must be implemented by subclasses.
     *
     * @return the event type
     */
    protected abstract String getEventType();
}
