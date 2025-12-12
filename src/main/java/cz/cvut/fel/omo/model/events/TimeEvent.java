package cz.cvut.fel.omo.model.events;

public class TimeEvent extends Event {

    public TimeEvent(String message, EventSeverity severity) {
        super(message, severity);
    }

    @Override
    protected String getEventType() {
        return "TIME_EVENT";
    }
}
