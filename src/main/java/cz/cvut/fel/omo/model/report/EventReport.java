package cz.cvut.fel.omo.model.report;


import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.service.SmartHomeSystem;

import java.time.format.DateTimeFormatter;

public class EventReport {
    private final StringBuilder builder = new StringBuilder();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String getStringBuilderResult() {

        generateReport();
        return builder.toString();
    }

    private void generateReport() {
        SmartHomeSystem system = SmartHomeSystem.getInstance();

        for (Event event : system.getEvents()) {
            String formattedTime = event.getTimestamp().format(FORMATTER);

            builder.append(String.format("[%s] | %-8s | %s\n",
                    formattedTime,
                    event.getSeverity().toString(),
                    event.getMessage()
            ));
        }
        builder.append("\n==================================================\n");
        builder.append(String.format("Celkový počet událostí: %d", system.getEvents().size()));
        builder.append("\n==================================================");
    }
}
