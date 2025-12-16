package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

/**
 * Visitor implementation that generates a textual report
 * describing the configuration of the house.
 * <p>
 * The report includes house structure (floors, rooms),
 * devices, entities and sport equipment.
 */
public class HouseConfigurationReport implements Visitor {
    private final StringBuilder builder = new StringBuilder();
    private int depth = 0;

    public HouseConfigurationReport() {
    }

    /**
     * Returns the generated report content.
     *
     * @return formatted configuration report
     */
    public String getStringBuilderResult() {
        builder.append("\n==================================================");
        return builder.toString();
    }

    /** Appends indentation based on current depth level. */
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
        depth--;
        appendIndent();
        builder.append("-> PATRO (Floor): ").append(floor.getNumber()).append("\n");
        depth++;
    }

    @Override
    public void visit(Room room) {
        depth--;
        appendIndent();
        builder.append("--> MÍSTNOST (Room): ").append(room.getName()).append("\n");
        depth++;
    }

    @Override
    public void visit(Device device) {
        appendIndent();
        builder.append("- Zařízení (Device): [").append(device.getType()).append("] ").append(device.getName())
                .append(" | ID: ").append(device.getId())
                .append(" | Spotřeba: ").append(device.getPowerConsumption()).append("W\n");
    }

    @Override
    public void visit(Entity entity) {
        appendIndent();
        builder.append("- Entita (Osoba/Zvíře): ").append(entity.getName())
                .append(" | Jméno: ").append(entity.getName()).append("\n");
    }

    @Override
    public void visit(SportEquipment sportEquipment) {
        appendIndent();
        builder.append("- Sportovní Vybavení: ").append(sportEquipment.getName())
                .append(" | ID: ").append(sportEquipment.getId()).append("\n");
    }
}
