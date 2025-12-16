package cz.cvut.fel.omo.model.entity;

import lombok.Getter;

/**
 * Represents a Pet entity, which is an Entity with a specific type (e.g., dog, cat).
 */
@Getter
public class Pet extends Entity {
    /**
     * Type of the pet (e.g., dog, cat).
     */
    private final String type;

    /**
     * Constructs a Pet with a name and a type.
     *
     * @param name the pet's name
     * @param type the pet type
     */
    public Pet(String name, String type) {
        super(name);
        this.type = type;
    }
}
