package cz.cvut.fel.omo.model.sports_equipment.pool;

import cz.cvut.fel.omo.model.entity.Person;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class SportEquipmentPool {
    @Getter
    private List<SportEquipment> equipment;
    private List<Person> waitingQueue;

    public SportEquipmentPool() {
        this.equipment = new ArrayList<>();
        this.waitingQueue = new ArrayList<>();
    }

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
            System.out.println(String.format("%s borrowed %s", person.getName(), available.getName()));
            return true;
        }

        person.startWaitingFor(type);
        addToWaitingQueue(person);
        System.out.println(String.format("%s added to waiting queue for %s",
                person.getName(), type.getSimpleName()));
        return false;
    }

    private void addToWaitingQueue(Person person) {
        if (!waitingQueue.contains(person)) {
            waitingQueue.add(person);
        }
    }

    public SportEquipment borrowEquipment(Class<? extends SportEquipment> type) {
        for (SportEquipment item : equipment) {
            if (type.isInstance(item) && item.isAvailable()) {
                item.acquire();
                return item;
            }
        }
        return null;
    }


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
        System.out.println(String.format("%s returned %s to pool", person.getName(), returned.getName()));
        notifyWaitingPersons(returned.getClass());
    }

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

    private void notifyWaitingPersons(Class<? extends SportEquipment> returnedType) {
        for (Person waitingPerson : waitingQueue) {
            if (waitingPerson.getWaitingForType() != null &&
                    waitingPerson.getWaitingForType().equals(returnedType)) {

                SportEquipment equipment = borrowEquipment(returnedType);
                if (equipment != null) {
                    waitingPerson.gainEquipment(equipment);
                    waitingQueue.remove(waitingPerson);
                    System.out.println(String.format("Waiting person %s got %s",
                            waitingPerson.getName(), equipment.getName()));
                    return;
                }
            }
        }
    }

    public void addEquipment(SportEquipment item) {
        equipment.add(item);
    }

    public int getAvailableCount(Class<? extends SportEquipment> type) {
        int count = 0;
        for (SportEquipment item : equipment) {
            if (type.isInstance(item) && item.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public List<SportEquipment> getAllEquipment() {
        return new ArrayList<>(equipment);
    }
}
