package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

import java.util.HashMap;
import java.util.Map;

/**
 * Visitor that calculates and reports energy consumption
 * for the house, floors and rooms.
 */
public class ConsumptionReport implements Visitor {
    private final StringBuilder builder = new StringBuilder();
    private int depth = 0;

    private double totalConsumption = 0;
    private final Map<Floor, Double> floorConsumption = new HashMap<>();
    private final Map<Room, Double> roomConsumption = new HashMap<>();

    private Floor currentFloor = null;
    private Room currentRoom = null;

    /**
     * Returns the generated consumption report.
     *
     * @return formatted consumption report
     */
    public String getStringBuilderResult() {
        if (currentRoom != null) {
            printRoomSummary(currentRoom);
        }
        if (currentFloor != null) {
            printFloorSummary(currentFloor);
        }

        builder.append("\n==================================================\n");
        builder.append(String.format("CELKOVÁ SPOTŘEBA DOMU: %.2f kWh", totalConsumption));
        return builder.toString();
    }

    /**
     * Prints the total energy consumption summary
     * for the given room.
     *
     * @param room room whose consumption is summarized
     */
    private void printRoomSummary(Room room) {
        double consumption = roomConsumption.getOrDefault(room, 0.0);
        depth--;
        appendIndent();
        builder.append(String.format("--> SOUČET MÍSTNOSTI: %.2f kWh\n", consumption));
        depth++;
    }

    /**
     * Prints the total energy consumption summary
     * for the given floor.
     *
     * @param floor floor whose consumption is summarized
     */
    private void printFloorSummary(Floor floor) {
        double consumption = floorConsumption.getOrDefault(floor, 0.0);
        depth--;
        appendIndent();
        builder.append(String.format("-> SOUČET PATRA: %.2f kWh\n", consumption));
        depth++;
    }

    /**
     * Appends indentation based on the current depth
     * of the house hierarchy.
     */
    private void appendIndent() {
        builder.append("  ".repeat(depth));
    }

    @Override
    public void visit(House house) {
        appendIndent();
        builder.append("🏠 DŮM: ").append(house.getAddress()).append("\n");
        depth++;
    }

    @Override
    public void visit(Floor floor) {
        if (currentFloor != null) {
            if (currentRoom != null) {
                printRoomSummary(currentRoom);
                currentRoom = null;
            }
            printFloorSummary(currentFloor);
        }

        currentFloor = floor;
        floorConsumption.put(floor, 0.0);

        depth--;
        appendIndent();
        builder.append("-> PATRO (Floor): ").append(floor.getNumber()).append("\n");
        depth++;
    }

    @Override
    public void visit(Room room) {
        if (currentRoom != null) {
            printRoomSummary(currentRoom);
        }

        currentRoom = room;
        roomConsumption.put(room, 0.0);

        depth--;
        appendIndent();
        builder.append("--> MÍSTNOST (Room): ").append(room.getName()).append("\n");
        depth++;
    }


    @Override
    public void visit(Device device) {
        double deviceEnergy = device.getEnergyConsumed();

        appendIndent();
        builder.append("- Zařízení: [").append(device.getType()).append("] ").append(device.getName())
                .append(String.format(" | Spotřebováno: %.2f kWh\n", deviceEnergy));

        if (currentRoom != null) {
            roomConsumption.put(currentRoom, roomConsumption.get(currentRoom) + deviceEnergy);
        }
        if (currentFloor != null) {
            floorConsumption.put(currentFloor, floorConsumption.get(currentFloor) + deviceEnergy);
        }
        totalConsumption += deviceEnergy;
    }

    @Override public void visit(Entity entity) {}
    @Override public void visit(SportEquipment sportEquipment) {}
}
