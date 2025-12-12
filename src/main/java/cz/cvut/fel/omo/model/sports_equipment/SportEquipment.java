package cz.cvut.fel.omo.model.sports_equipment;

public abstract class SportEquipment {
    private int id;
    private String name;
    private boolean isAvailable;

    public SportEquipment(int id, String name) {
        this.id = id;
        this.name = name;
        this.isAvailable = true;
    }




    public int getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return isAvailable; }

    public void acquire() { isAvailable = false; }
    public void release() { isAvailable = true; }
}
