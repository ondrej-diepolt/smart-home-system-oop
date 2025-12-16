package cz.cvut.fel.omo.model.sports_equipment.factory;

import cz.cvut.fel.omo.model.sports_equipment.Ball;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
/**
 * Factory for creating {@link Ball} instances.
 */
public class BallFactory implements SportEquipmentFactory {
    private static int idCounter = 0;

    @Override
    public SportEquipment create() {
        return new Ball(idCounter++);
    }
}
