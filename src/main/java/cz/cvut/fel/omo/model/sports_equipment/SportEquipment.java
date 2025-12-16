package cz.cvut.fel.omo.model.sports_equipment;

import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import lombok.Getter;

/**
 * Abstract base class representing sport equipment in the smart home.
 * <p>
 * Each equipment has a unique identifier, name and availability state.
 * Implements the {@link Visitable} interface to support the Visitor pattern
 * used for reporting.
 */
@Getter
public abstract class SportEquipment implements Visitable {
    /** Unique identifier of the equipment */
    private final int id;
    /** Human-readable name of the equipment */
    private final String name;
    /** Availability flag indicating whether the equipment can be borrowed */
    private boolean isAvailable;

    /**
     * Creates a new sport equipment instance.
     *
     * @param id   unique identifier
     * @param name equipment name
     */
    public SportEquipment(int id, String name) {
        this.id = id;
        this.name = name;
        this.isAvailable = true;
    }

    /**
     * Marks the equipment as borrowed.
     */
    public void acquire() { isAvailable = false; }

    /**
     * Marks the equipment as available again.
     */
    public void release() { isAvailable = true; }

    /**
     * Accepts a visitor for reporting purposes.
     *
     * @param visitor visitor instance
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
