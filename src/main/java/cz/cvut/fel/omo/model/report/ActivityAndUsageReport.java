package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Person;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Collects and generates a report about device usage
 * and activities of persons.
 */
public class ActivityAndUsageReport {
    private final StringBuilder builder = new StringBuilder();
    private final Map<String, Integer> deviceUsageCounts = new HashMap<>();
    private final Map<String, List<String>> personActivities = new HashMap<>();

    /**
     * Records device usage.
     *
     * @param device used device
     */
    public void recordDeviceUsage(Device device) {
        deviceUsageCounts.merge(device.getName(), 1, Integer::sum);
    }

    /**
     * Records an activity performed by a person.
     *
     * @param person   person performing the activity
     * @param activity activity description
     */
    public void recordPersonActivity(Person person, String activity) {
        personActivities.computeIfAbsent(person.getName(), k -> new ArrayList<>()).add(activity);
    }

    /**
     * Returns the generated activity and usage report.
     *
     * @return formatted report
     */
    public String getStringBuilderResult() {
        builder.append("Device Usage Counts:\n");
        for (Map.Entry<String, Integer> entry : deviceUsageCounts.entrySet()) {
            builder.append(String.format("%s: %d\n", entry.getKey(), entry.getValue()));
        }

        builder.append("\nPerson Activities:\n");
        for (Map.Entry<String, List<String>> entry : personActivities.entrySet()) {
            builder.append(entry.getKey()).append(":\n");
            for (String act : entry.getValue()) {
                builder.append("  - ").append(act).append("\n");
            }
        }
        builder.append("\n==================================================\n");
        return builder.toString();
    }

}
