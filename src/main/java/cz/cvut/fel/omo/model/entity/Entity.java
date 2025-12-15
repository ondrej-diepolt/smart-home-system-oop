package cz.cvut.fel.omo.model.entity;

import cz.cvut.fel.omo.model.house.Room;
import lombok.Getter;
import lombok.Setter;

public abstract class Entity {
    @Getter
    protected String name;
    @Getter
    @Setter
    private Room currentRoom;

    public Entity(String name) {
        this.name = name;
    }
}
