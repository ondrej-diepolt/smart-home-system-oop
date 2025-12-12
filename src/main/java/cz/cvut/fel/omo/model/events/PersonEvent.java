package cz.cvut.fel.omo.model.events;

import lombok.Getter;

@Getter
public class PersonEvent extends Event {
    private final String personName;

    public PersonEvent(String message, EventSeverity severity, String personName) {
        super(message, severity);
        this.personName = personName;
    }

    @Override
    protected String getEventType() {
        return "PERSON_EVENT";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s - Person: %s (at %s)",
                getSeverity(), getEventType(), getMessage(),
                personName, getTimestamp());
    }
}
