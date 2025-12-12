package cz.cvut.fel.omo.model.entity;

import lombok.Getter;

public class Pet extends Entity {
    @Getter
    private final String type;

    public Pet(String name, String type) {
        super(name);
        this.type = type;
    }
}
