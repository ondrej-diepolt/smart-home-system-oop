package cz.cvut.fel.omo.model.sports_equipment.pool;

import cz.cvut.fel.omo.model.entity.Person;
import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.model.event.PersonEvent;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import cz.cvut.fel.omo.service.SmartHomeSystem;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Pool managing shared sport equipment.
 * <p>
 * Allows persons to borrow and return equipment,
 * handles availability and waiting queue logic.
 */
@Getter
@Setter
public class SportEquipmentPool {
    /** All sport equipment managed by the pool */
    private List<SportEquipment> equipment;
    /** Queue of persons waiting for specific equipment type */
    private List<Person> waitingQueue;

    /**
     * Creates an empty sport equipment pool.
     */
    public SportEquipmentPool() {
        this.equipment = new ArrayList<>();
        this.waitingQueue = new ArrayList<>();
    }

    /**
     * Attempts to borrow sport equipment of given type for a person.
     *
     * @param person borrowing person
     * @param type   requested equipment type
     * @return {@code true} if equipment was successfully borrowed
     */
    public boolean borrowEquipmentForPerson(Person person, Class<? extends SportEquipment> type) {
        if (person == null || type == null) {
            System.out.println("Cannot borrow equipment: null person or type");
            return false;
        }

        if (!person.getState().canUseSportEquipment(type)) {
            System.out.println(person.getName() + " is not allowed to use " + type.getSimpleName());
            return false;
        }

        if (person.hasEquipment()) {
            System.out.println(String.format("%s already has equipment", person.getName()));
            return false;
        }

        SportEquipment available = borrowEquipment(type);

        if (available != null) {
            person.gainEquipment(available);

            String message = String.format("%s borrowed %s.", person.getName(), available.getName());
            System.out.println(message);

            SmartHomeSystem.getInstance().logEvent(
                new PersonEvent(message, EventSeverity.INFO, person.getName())
            );
            return true;
        }

        person.startWaitingFor(type);
        addToWaitingQueue(person);

        String message = String.format("%s added to waiting queue for %s.",
                person.getName(), type.getSimpleName());
        System.out.println(message);

        SmartHomeSystem.getInstance().logEvent(
            new PersonEvent(message, EventSeverity.INFO, person.getName())
        );
        return false;
    }

    /**
     * Adds a person to the waiting queue if they are not already present.
     * <p>
     * Prevents duplicate entries in the waiting queue.
     *
     * @param person person waiting for sport equipment
     */
    private void addToWaitingQueue(Person person) {
        if (!waitingQueue.contains(person)) {
            waitingQueue.add(person);
        }
    }

    /**
     * Borrows available equipment of given type.
     *
     * @param type equipment class
     * @return borrowed equipment or {@code null} if unavailable
     */
    public SportEquipment borrowEquipment(Class<? extends SportEquipment> type) {
        for (SportEquipment item : equipment) {
            if (type.isInstance(item) && item.isAvailable()) {
                item.acquire();
                return item;
            }
        }
        return null;
    }

    /**
     * Returns equipment borrowed by a person back to the pool.
     *
     * @param person returning person
     */
    public void returnEquipmentFromPerson(Person person) {
        if (person == null) {
            System.out.println("Cannot return equipment: null person");
            return;
        }

        SportEquipment returned = person.returnEquipment();
        if (returned == null) {
            System.out.println(String.format("%s has no equipment to return", person.getName()));
            return;
        }

        returnEquipment(returned);

        String message = String.format("%s returned %s to pool.", person.getName(), returned.getName());
        System.out.println(message);
        SmartHomeSystem.getInstance().logEvent(
            new PersonEvent(message, EventSeverity.INFO, person.getName())
        );
        notifyWaitingPersons(returned.getClass());
    }

    /**
     * Returns equipment to the pool and marks it as available.
     *
     * @param item returned equipment
     */
    public void returnEquipment(SportEquipment item) {
        if (item == null) {
            System.out.println("Cannot return null equipment to pool");
            return;
        }

        if (equipment.contains(item)) {
            item.release();
            System.out.println(String.format("Equipment %s returned to pool", item.getName()));
        } else {
            System.out.println(String.format("Equipment %s is not part of this pool", item.getName()));
        }
    }

    /**
     * Notifies waiting persons when equipment of given type becomes available.
     *
     * @param returnedType returned equipment type
     */
    private void notifyWaitingPersons(Class<? extends SportEquipment> returnedType) {
        for (Person waitingPerson : waitingQueue) {
            if (waitingPerson.getWaitingForType() != null &&
                    waitingPerson.getWaitingForType().equals(returnedType)) {

                SportEquipment equipment = borrowEquipment(returnedType);
                if (equipment != null) {
                    waitingPerson.gainEquipment(equipment);
                    waitingQueue.remove(waitingPerson);

                    String message = String.format("Waiting person %s got %s from pool.",
                            waitingPerson.getName(), equipment.getName());
                    System.out.println(message);

                    SmartHomeSystem.getInstance().logEvent(
                            new PersonEvent(message, EventSeverity.INFO, waitingPerson.getName())
                    );
                    return;
                }
            }
        }
    }

    /**
     * Adds equipment to the pool.
     *
     * @param item equipment to add
     */
    public void addEquipment(SportEquipment item) {
        equipment.add(item);
    }
}
