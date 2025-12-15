package cz.cvut.fel.omo;

import cz.cvut.fel.omo.config.HouseConfig;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.service.SmartHomeSystem;

public class Main {
    public static void main(String[] args) {
        House house = HouseConfig.configHouse();
        SmartHomeSystem smartHomeSystem = SmartHomeSystem.getInstance();
        smartHomeSystem.setHouse(house);
        smartHomeSystem.simulate();
    }
}