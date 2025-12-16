package cz.cvut.fel.omo.model.sports_equipment.factory;

import cz.cvut.fel.omo.model.sports_equipment.Skis;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
/**
 * Factory for creating {@link Skis} instances.
 */
public class SkisFactory implements SportEquipmentFactory {
    private static int idCounter = 0;

    @Override
    public SportEquipment create() {
        return new Skis(idCounter++);
    }
}
