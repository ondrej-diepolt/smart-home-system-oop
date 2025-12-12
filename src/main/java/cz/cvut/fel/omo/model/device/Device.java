package cz.cvut.fel.omo.model.device;

public abstract class Device {
    private int id;
    private String name;
    private DeviceState state;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // TODO: State pattern metody
}
