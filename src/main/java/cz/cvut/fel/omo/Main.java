package cz.cvut.fel.omo;

import cz.cvut.fel.omo.config.HouseConfig;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.service.SmartHomeSystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- STARTING SMART HOME SIMULATION ---");

        House house = HouseConfig.configHouse();

        SmartHomeSystem smartHomeSystem = SmartHomeSystem.getInstance();
        smartHomeSystem.setHouse(house);

        int totalSimulationDays = 2;
        int ticksPerDay = 24;
        double hoursPerTick = 1.0;

        System.out.printf("Simulation for %d days, %d ticks per day.%n", totalSimulationDays, ticksPerDay);
        System.out.printf("Total ticks: %d%n", totalSimulationDays * ticksPerDay);

        smartHomeSystem.startSimulation(totalSimulationDays * ticksPerDay, hoursPerTick);

        System.out.println("\n--- GENERATING REPORTS ---");
        smartHomeSystem.generateReports();
        System.out.println("--- SIMULATION FINISHED ---");
    }
}