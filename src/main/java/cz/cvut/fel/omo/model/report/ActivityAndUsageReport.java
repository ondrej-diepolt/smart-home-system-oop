package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.entity.Person;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActivityAndUsageReport {
    private final StringBuilder builder = new StringBuilder();
    private final Map<String, Integer> deviceUsageCounts = new HashMap<>();
    private final Map<String, List<String>> personActivities = new HashMap<>();

    public void recordDeviceUsage(Device device) {
        deviceUsageCounts.merge(device.getName(), 1, Integer::sum);
    }

    public void recordPersonActivity(Person person, String activity) {
        personActivities.computeIfAbsent(person.getName(), k -> new ArrayList<>()).add(activity);
    }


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
