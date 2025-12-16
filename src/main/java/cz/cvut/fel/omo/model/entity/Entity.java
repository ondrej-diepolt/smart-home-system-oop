package cz.cvut.fel.omo.model.entity;

import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import lombok.Getter;
import lombok.Setter;
/**
 * Abstract class representing a generic Entity in the system,
 * e.g., person or pet.
 * Implements Visitable for Visitor pattern support.
 */
@Getter
@Setter
public abstract class Entity implements Visitable {
    /**
     * Name of the entity.
     */
    protected String name;
    /**
     * Current room where the entity is located.
     */
    private Room currentRoom;

    /**
     * Constructs an entity with a given name.
     *
     * @param name the name of the entity
     */
    public Entity(String name) {
        this.name = name;
    }

    /**
     * Accepts a visitor for the Visitor pattern.
     *
     * @param visitor the visitor to accept
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    /**
     * Moves the entity to a specified room.
     *
     * @param room the target room to move to
     */
    public void moveToRoom(Room room) {
        if (room == null) {
            return;
        }
        this.currentRoom = room;
    }
}
