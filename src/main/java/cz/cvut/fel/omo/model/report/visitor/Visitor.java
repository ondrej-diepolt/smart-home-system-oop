package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

public interface Visitor {
    public void visit(House house);
    public void visit(Floor floor);
    public void visit(Room room);
    public void visit(Device device);
    public void visit(Entity entity);
    public void visit(SportEquipment sportEquipment);
}
