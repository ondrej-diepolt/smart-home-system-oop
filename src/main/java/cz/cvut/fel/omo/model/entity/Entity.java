package cz.cvut.fel.omo.model.entity;

import lombok.Getter;

public abstract class Entity {
    @Getter
    protected String name;

    public Entity(String name) {
        this.name = name;
    }
}
