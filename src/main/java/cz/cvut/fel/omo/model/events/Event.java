package cz.cvut.fel.omo.model.events;

import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public abstract class Event {
    private final String message;
    private final EventSeverity severity;
    private final LocalDateTime timestamp;

    public Event(String message, EventSeverity severity) {
        this.message = message;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
    }


    protected abstract String getEventType();
}
