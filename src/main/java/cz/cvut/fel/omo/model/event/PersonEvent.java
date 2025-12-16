package cz.cvut.fel.omo.model.event;

import lombok.Getter;

/**
 * Represents an event related to a person.
 */
@Getter
public class PersonEvent extends Event {
    /**
     * The name of the person related to this event.
     */
    private final String personName;

    /**
     * Constructs a PersonEvent with message, severity, and person name.
     *
     * @param message    the event message
     * @param severity   the event severity
     * @param personName the related person's name
     */
    public PersonEvent(String message, EventSeverity severity, String personName) {
        super(message, severity);
        this.personName = personName;
    }

    /**
     * Returns the event type identifier.
     *
     * @return "PERSON_EVENT"
     */
    @Override
    protected String getEventType() {
        return "PERSON_EVENT";
    }

    /**
     * Returns a string representation of the person event.
     *
     * @return formatted string with severity, type, message, person name, and timestamp
     */
    @Override
    public String toString() {
        return String.format("[%s] %s: %s - Person: %s (at %s)",
                getSeverity(), getEventType(), getMessage(),
                personName, getTimestamp());
    }
}
