package cz.cvut.fel.omo.model.house;

import java.util.List;

public class Floor {
    private int number;
    private List<Room> rooms;

    public Floor(int number, List<Room> rooms) {
        this.number = number;
        this.rooms = rooms;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }
}
