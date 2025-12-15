package cz.cvut.fel.omo.model.entity;

import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.model.event.PersonEvent;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.service.SmartHomeSystem;
import lombok.Getter;
import lombok.Setter;

public abstract class Entity implements Visitable {
    @Getter
    protected String name;
    @Getter
    @Setter
    private Room currentRoom;

    public Entity(String name) {
        this.name = name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void moveToRoom(Room room) {
        if (room == null) {
            return;
        }
        this.currentRoom = room;
    }
}
