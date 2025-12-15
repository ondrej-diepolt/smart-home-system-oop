package cz.cvut.fel.omo.model.house;

import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.device.Device;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Floor implements Visitable {
    private final int number;
    @Getter
    private final List<Room> rooms;

    public Floor(int number) {
        this.number = number;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void removeRoom(Room room) {
        rooms.remove(room);
    }

    public List<Device> getAllDevices() {
        List<Device> allDevices = new ArrayList<>();
        for (Room room : rooms) {
            allDevices.addAll(room.getDevices());
        }
        return allDevices;
    }

    public List<Sensor> getAllSensors() {
        List<Sensor> allSensors = new ArrayList<>();
        for (Room room : rooms) {
            allSensors.addAll(room.getSensors());
        }
        return allSensors;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }
}
