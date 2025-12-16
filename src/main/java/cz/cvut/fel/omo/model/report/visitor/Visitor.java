package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

/**
 * Visitor interface for report generation.
 * <p>
 * Part of the Visitor design pattern.
 */
public interface Visitor {
    /**
     * Visits a house element.
     *
     * @param house visited house
     */
    void visit(House house);

    /**
     * Visits a floor element.
     *
     * @param floor visited floor
     */
    void visit(Floor floor);

    /**
     * Visits a room element.
     *
     * @param room visited room
     */
    void visit(Room room);

    /**
     * Visits a device element.
     *
     * @param device visited device
     */
    void visit(Device device);

    /**
     * Visits an entity (person or animal).
     *
     * @param entity visited entity
     */
    void visit(Entity entity);

    /**
     * Visits a sport equipment element.
     *
     * @param sportEquipment visited sport equipment
     */
    void visit(SportEquipment sportEquipment);
}
