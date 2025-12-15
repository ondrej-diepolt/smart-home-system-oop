package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

public class HouseConfigurationReport implements Visitor {
    private final StringBuilder builder = new StringBuilder();

    public HouseConfigurationReport() {
    }

    public String getStringBuilderResult() {
        builder.append("\n==================================================");
        return builder.toString();
    }

    @Override
    public void visit(House house) {
        builder.append("🏠 HOUSE address: ").append(house.getAddress()).append("\n");
    }

    @Override
    public void visit(Floor floor) {
        builder.append("-> Floor number: ").append(floor.getNumber()).append("\n");
    }

    @Override
    public void visit(Room room) {
        builder.append("-> Room: ").append(room.getName()).append(")\n");
    }

    @Override
    public void visit(Device device) {
        builder.append("- Device: [").append(device.getType()).append("] ").append(device.getName())
                .append(" | ID: ").append(device.getId())
                .append(" | Power: ").append(device.getPowerConsumption()).append("W\n");
    }

    @Override
    public void visit(Entity entity) {
        builder.append("   - Entity: ").append(entity.getName())
                .append(" | Name: ").append(entity.getName()).append("\n");
    }

    @Override
    public void visit(SportEquipment sportEquipment) {
        builder.append("   - Sportovní Vybavení: ").append(sportEquipment.getName())
                .append(" | ID: ").append(sportEquipment.getId()).append("\n");
    }
}
