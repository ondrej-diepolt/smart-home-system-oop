package cz.cvut.fel.omo.model.report;


import cz.cvut.fel.omo.model.event.DeviceEvent;
import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.service.SmartHomeSystem;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Generates a report of all events recorded in the smart home system.
 */
public class EventReport {
    private final StringBuilder builder = new StringBuilder();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Generates and returns the event report.
     *
     * @return formatted event report
     */
    public String getStringBuilderResult() {
        generateReport();
        return builder.toString();
    }

    /** Generates the report content from system events. */
    private void generateReport() {
        SmartHomeSystem system = SmartHomeSystem.getInstance();
        List<Event> events = system.getEvents();

        builder.append("\n");
        builder.append(String.format(
                "| %-19s | %-8s | %-11s | %-13s | %s\n",
                "Time", "Severity", "Type", "Device", "Message"
        ));
        builder.append("---------------------------------------------------------------------\n");

        for (Event event : events) {
            String time = event.getTimestamp().format(FORMATTER);
            String severity = event.getSeverity().toString();
            String type = event.getClass().getSimpleName();

            String deviceName = "-";
            if (event instanceof DeviceEvent deviceEvent) {
                deviceName = deviceEvent.getDevice().getName();
            }

            builder.append(String.format(
                    "| %-19s | %-8s | %-11s | %-13s | %s\n",
                    time,
                    severity,
                    type,
                    deviceName,
                    event.getMessage()
            ));
        }

        builder.append("---------------------------------------------------------------------\n");
        builder.append("Total events: ").append(events.size()).append("\n");
        builder.append("=====================================================================\n");
    }
}
