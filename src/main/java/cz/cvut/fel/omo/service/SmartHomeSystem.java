package cz.cvut.fel.omo.service;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.entity.Entity;
import cz.cvut.fel.omo.model.entity.Person;
import cz.cvut.fel.omo.model.event.DeviceEvent;
import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.model.event.TimeEvent;
import cz.cvut.fel.omo.model.event.handler.*;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.observer.Observer;
import cz.cvut.fel.omo.model.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.model.report.visitor.TextFileReportVisitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.sports_equipment.Ball;
import cz.cvut.fel.omo.model.sports_equipment.Bike;
import cz.cvut.fel.omo.model.sports_equipment.Skis;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * Singleton class representing the smart home system.
 * It observes sensors, manages events, controls devices,
 * and simulates activities within a smart house environment.
 */
@Getter
@Setter
public final class SmartHomeSystem implements Observer {
    /**
     * Singleton instance of SmartHomeSystem.
     */
    private static SmartHomeSystem instance;
    /**
     * List of all events in the system.
     */
    private List<Event> events;
    /**
     * List of currently active repair events.
     */
    private List<Event> activeRepairEvents;
    /**
     * Report object to track activity and device usage.
     */
    private ActivityAndUsageReport activityAndUsageReport;
    /**
     * Chain of responsibility handler for event severity processing.
     */
    private EventHandler eventChain;
    /**
     * Reference to the House object controlled by this system.
     */
    private House house;
    /**
     * Visitor for generating text file reports.
     */
    private TextFileReportVisitor textFileReportVisitor;
    /**
     * Current simulation tick count.
     */
    private int currentTick = 0;
    /**
     * Random number generator for simulating events and choices.
     */
    private Random random = new Random();

    /**
     * Private constructor for singleton pattern.
     */
    private SmartHomeSystem() {
        this.events = new ArrayList<>();
        this.textFileReportVisitor = new TextFileReportVisitor();
        this.activeRepairEvents = new ArrayList<>();
        this.activityAndUsageReport = new ActivityAndUsageReport();
        initializeEventChain();
    }

    /**
     * Returns the singleton instance of SmartHomeSystem.
     * @return instance of SmartHomeSystem
     */
    public static SmartHomeSystem getInstance() {
        if (instance == null) {
            instance = new SmartHomeSystem();
        }
        return instance;
    }

    /**
     * Receives updates from sensors and reacts accordingly.
     * @param source sensor type/source string
     * @param value measured value from sensor
     */
    @Override
    public void update(String source, double value) {
        if (source.contains("Sensor")) {
            handleSensorUpdate(source, value);
        }
    }

    /**
     * Handles sensor updates by delegating to specific reaction methods.
     * @param sensorType type of sensor (e.g. TemperatureSensor)
     * @param value sensor value
     */
    private void handleSensorUpdate(String sensorType, double value) {
        System.out.println(String.format("Sensor update: %s = %.1f", sensorType, value));

        switch (sensorType) {
            case "TemperatureSensor" -> reactToTemperature(value);
            case "RainSensor" -> reactToRain(value);
            case "WindSensor" -> reactToWind(value);
        }
    }

    /**
     * Reacts to wind sensor data.
     * If wind speed is above threshold, closes window shades.
     * @param windSpeed wind speed in km/h
     */
    private void reactToWind(double windSpeed) {
        if (windSpeed > 30.0) {
            System.out.println(String.format("AUTOMATION: Strong wind detected (%.1f km/h). Checking window shades.", windSpeed));
            closeWindowShadesDueToWeather(windSpeed, "Warning: High wind (%.1f km/h). External protection engaged.");
        }
    }

    /**
     * Reacts to temperature sensor data.
     * Turns air conditioners on or off based on temperature.
     * @param temperature temperature in degrees Celsius
     */
    private void reactToTemperature(double temperature) {
        for (Device device : house.getAllDevices()) {
            if (device.getType() == DeviceType.AIR_CONDITIONER) {
                if (temperature > 30.0 && device.isOff()) {
                    device.turnOn();
                    String message = String.format("AUTOMATION: High temperature detected (%.1f °C). Turning ON %s.", temperature, device.getName());
                    logEvent(new DeviceEvent(message, EventSeverity.INFO, device));
                } else if (temperature < 30.0 && device.isOn()) {
                    device.turnOff();
                    String message = String.format("AUTOMATION: Temperature normalized (%.1f °C). Turning OFF %s.", temperature, device.getName());
                    logEvent(new DeviceEvent(message, EventSeverity.INFO, device));
                }
            }
        }
    }

    /**
     * Reacts to rain sensor data.
     * Closes window shades when heavy rain is detected.
     * @param rainfall rainfall amount
     */
    private void reactToRain(double rainfall) {
        if (rainfall > 5.0) {
            System.out.println("AUTOMATION: Heavy rain detected (%.1f). Closing window shades.".formatted(rainfall));
            closeWindowShadesDueToWeather(rainfall, "Heavy rain (%.1f). Window shades closed.");
        }
    }

    /**
     * Closes all window shades that are currently on due to weather condition.
     * @param value measured weather parameter (e.g., wind speed, rainfall)
     * @param messageTemplate message template for logging the event
     */
    private void closeWindowShadesDueToWeather(double value, String messageTemplate) {
        for (Device device : house.getAllDevices()) {
            if (device.getType() == DeviceType.WINDOW_SHADE && device.isOn()) {
                device.turnOff();
                logEvent(new DeviceEvent(String.format(messageTemplate, value), EventSeverity.INFO, device));
            }
        }
    }

    /**
     * Registers a sensor to this observer system.
     * @param sensor sensor to be registered
     */
    public void registerSensor(Sensor sensor) {
        if (sensor == null) {
            System.out.println("Cannot register null sensor");
            return;
        }
        sensor.registerObserver(this);
        System.out.println(String.format("Sensor %s registered", sensor.getType()));
    }

    /**
     * Registers all sensors present in the house.
     */
    private void registerAllSensors() {
        if (house == null) {
            System.out.println("Cannot register sensors - house not set");
            return;
        }

        for (Sensor sensor : house.getAllSensors()) {
            registerSensor(sensor);
        }
        System.out.println("All sensors registered");
    }

    /**
     * Initializes the chain of responsibility for event handling.
     * Sets up the order of event severity handlers.
     */
    private void initializeEventChain() {
        EventHandler critical = new CriticalEventHandler();
        EventHandler high = new HighEventHandler();
        EventHandler medium = new MediumEventHandler();
        EventHandler low = new LowEventHandler();
        EventHandler info = new InfoEventHandler();

        critical.setNext(high);
        high.setNext(medium);
        medium.setNext(low);
        low.setNext(info);

        this.eventChain = critical;
    }

    /**
     * Adds an event to the event list and processes it through the handler chain.
     * @param event event to be logged
     */
    public void logEvent(Event event) {
        events.add(event);
        eventChain.handle(event);
    }

    /**
     * Generates reports of the house.
     */
    public void generateReports() {
        textFileReportVisitor.reportVisit(house);
        System.out.println("REPORTS GENERATED");
    }

    /**
     * Starts the smart home simulation.
     * @param totalTicks total number of simulation ticks
     * @param tickHours duration of each tick in simulated hours
     */
    public void startSimulation(int totalTicks, double tickHours) {
        if (house == null) {
            System.out.println("Cannot start simulation - house not set.");
            return;
        }

        registerAllSensors();

        for (currentTick = 1; currentTick <= totalTicks; currentTick++) {
            System.out.println("\n==================================================");
            System.out.printf("SIMULATION TICK: %d (Simulated Hour: %.1f)\n", currentTick, currentTick * tickHours);
            System.out.println("==================================================");

            logEvent(new TimeEvent(String.format("New simulation hour: %.1f", currentTick * tickHours), EventSeverity.INFO));

            nextTick(tickHours);

            if (random.nextDouble() < 0.9) {
                simulateRandomBreakdown();
            }
        }
    }

    /**
     * Advances the simulation by one tick.
     * Entities act, devices are used and degraded, sensors are measured.
     * @param tickHours length of the tick in hours
     */
    private void nextTick(double tickHours) {
        actEntities(tickHours);
        useAndDegradeDevices(tickHours);
        measureSensors();
    }

    /**
     * Finds the highest severity repair event from active repair events.
     * @return the DeviceEvent that needs repair or null if none found
     */
    private DeviceEvent findRepairEvent() {
        if (activeRepairEvents.isEmpty()) return null;

        return activeRepairEvents.stream()
                .filter(e -> e instanceof DeviceEvent)
                .map(e -> (DeviceEvent) e)
                .max(Comparator.comparing(Event::getSeverity))
                .orElse(null);
    }

//    // ========== 2. FÁZE I: AKCE ENTIT ==========
//    private void actEntities(double tickHours) {
//        if (house.getEntities() == null) return;
//
//        SportEquipmentPool pool = house.getSportEquipmentPool();
//
//        for (Entity entity : house.getEntities()) {
//            if (entity instanceof Person person) {
//
//                // 1. PRIORITNÍ BLOK: OPRAVA ŘÍZENÁ UDÁLOSTMI (Chain of Responsibility)
//                if (person.getState().canRepairDevices()) {
//                    DeviceEvent repairEvent = findRepairEvent();
//
//                    if (repairEvent != null) {
//                        Device brokenDevice = repairEvent.getDevice();
//
//                        // a) KONTROLA PLATNOSTI A OCHRANA PŘED NullPointerException
//                        if (brokenDevice.getRoom() == null) {
//                            System.err.println(String.format("WARNING: Device %s (ID: %s) has NULL Room. Removing event.",
//                                    brokenDevice.getName(), brokenDevice.getId()));
//                            activeRepairEvents.remove(repairEvent);
//                            continue;
//                        }
//
//                        // b) Kontrola, zda událost není zastaralá (zařízení již opraveno)
//                        if (!brokenDevice.isBroken()) {
//                            activeRepairEvents.remove(repairEvent);
//                            continue;
//                        }
//
//                        // c) POHYB k zařízení
//                        if (person.getCurrentRoom() != brokenDevice.getRoom()) {
//                            person.moveToRoom(brokenDevice.getRoom());
//                            System.out.println(String.format("PRIORITY: %s is heading to %s to repair %s.",
//                                    person.getName(), brokenDevice.getRoom().getName(), brokenDevice.getName()));
//                            continue; // Konec tahu po přesunu
//                        }
//
//                        // d) OPRAVA a VYŘEŠENÍ UDÁLOSTI
//                        person.repairDevice(brokenDevice);
//                        activeRepairEvents.remove(repairEvent);
//                        System.out.println(String.format("EVENT RESOLVED: %s repaired %s, clearing event from queue.",
//                                person.getName(), brokenDevice.getName()));
//
//                        continue; // Konec tahu
//                    }
//                }
//
//                // ******************************************************
//                // *** NOVÝ BLOK: INTERAKCE SE SPORTOVNÍM VYBAVENÍM ***
//                // ******************************************************
//
//                // a) VRACENÍ: Pokud osoba má vybavení a náhodně se rozhodne ho vrátit (70% šance)
//                if (person.hasEquipment() && random.nextDouble() < 0.7) {
//                    pool.returnEquipmentFromPerson(person);
//                    activityAndUsageReport.recordPersonActivity(person, "Returned sport equipment");
//                    continue; // Konec tahu
//                }
//
//                if (!person.hasEquipment() && random.nextDouble() < 0.1) {
//
//                    Class<? extends SportEquipment> desiredType = getRandomSportEquipmentType(random);
//
//                    if (desiredType != null) {
//                        boolean success = pool.borrowEquipmentForPerson(person, desiredType);
//
//                        if (success) {
//                            moveToEquipmentRoom(person);
//                            activityAndUsageReport.recordPersonActivity(person, "Borrowed sport equipment: " + desiredType.getSimpleName());
//                            continue;
//                        }
//                    }
//                }
//                // 2. Náhodné akce (pouze pokud nebyla žádná urgentní oprava)
//
//                // Náhodný pohyb
//                if (random.nextDouble() < 0.2) {
//                    List<Room> allRooms = house.getAllRooms();
//                    if (allRooms != null && !allRooms.isEmpty()) {
//                        Room newRoom = allRooms.get(random.nextInt(allRooms.size()));
//                        person.moveToRoom(newRoom);
//                        activityAndUsageReport.recordPersonActivity(person, "Moved to " + newRoom.getName());
//                        System.out.println(String.format("%s moved to %s.", person.getName(), newRoom.getName()));
//                    }
//                }
//
//                // Náhodné použití/toggle zařízení
//                if (person.getCurrentRoom() != null && !person.getCurrentRoom().getDevices().isEmpty()) {
//                    Device randomDevice = person.getCurrentRoom().getDevices().get(
//                            random.nextInt(person.getCurrentRoom().getDevices().size()));
//
//                    // POUZE ZAPÍNÁNÍ/VYPÍNÁNÍ FUNKČNÍHO ZAŘÍZENÍ (žádné náhodné opravy)
//                    if (!randomDevice.isBroken() && random.nextDouble() < 0.5) {
//                        if (randomDevice.isOn()){
//                            person.turnOffDevice(randomDevice);
//                            activityAndUsageReport.recordPersonActivity(person, "Turned OFF device " + randomDevice.getName());
//                        }else{
//                            person.turnOnDevice(randomDevice);
//                            activityAndUsageReport.recordPersonActivity(person, "Turned ON device " + randomDevice.getName());
//                        }
//                    }
//                }
//            }
//        }
//    }

    /**
     * Makes all entities act in the simulation tick.
     * Includes repairs, sport equipment handling, random movement, and device toggling.
     * @param tickHours length of the simulation tick
     */
    private void actEntities(double tickHours) {
        if (house.getEntities() == null) return;

        SportEquipmentPool pool = house.getSportEquipmentPool();

        for (Entity entity : house.getEntities()) {
            if (entity instanceof Person person) {
                if (tryHandleRepairForPerson(person)) continue;
                if (tryHandleSportEquipmentForPerson(person, pool)) continue;
                handleRandomActionsForPerson(person);
            }
        }
    }

    /**
     * Attempts to handle repair tasks for a person.
     * @param person person performing repair actions
     * @return true if the person performed a repair related action, false otherwise
     */
    private boolean tryHandleRepairForPerson(Person person) {
        if (!person.getState().canRepairDevices()) return false;

        DeviceEvent repairEvent = findRepairEvent();
        if (repairEvent == null) return false;

        Device brokenDevice = repairEvent.getDevice();

        if (brokenDevice.getRoom() == null) {
            System.err.println(String.format("WARNING: Device %s (ID: %s) has NULL Room. Removing event.",
                    brokenDevice.getName(), brokenDevice.getId()));
            activeRepairEvents.remove(repairEvent);
            return true;
        }

        if (!brokenDevice.isBroken()) {
            activeRepairEvents.remove(repairEvent);
            return true;
        }

        if (person.getCurrentRoom() != brokenDevice.getRoom()) {
            person.moveToRoom(brokenDevice.getRoom());
            System.out.println(String.format("PRIORITY: %s is heading to %s to repair %s.",
                    person.getName(), brokenDevice.getRoom().getName(), brokenDevice.getName()));
            return true;
        }

        person.repairDevice(brokenDevice);
        activeRepairEvents.remove(repairEvent);
        System.out.println(String.format("EVENT RESOLVED: %s repaired %s, clearing event from queue.",
                person.getName(), brokenDevice.getName()));
        return true;
    }

    /**
     * Handles borrowing and returning sport equipment for a person.
     * @param person person involved
     * @param pool sport equipment pool
     * @return true if an equipment action was performed, false otherwise
     */
    private boolean tryHandleSportEquipmentForPerson(Person person, SportEquipmentPool pool) {
        if (person.hasEquipment() && random.nextDouble() < 0.7) {
            pool.returnEquipmentFromPerson(person);
            activityAndUsageReport.recordPersonActivity(person, "Returned sport equipment");
            return true;
        }

        if (!person.hasEquipment() && random.nextDouble() < 0.1) {
            Class<? extends SportEquipment> desiredType = getRandomSportEquipmentType(random);
            if (desiredType != null) {
                boolean success = pool.borrowEquipmentForPerson(person, desiredType);
                if (success) {
                    moveToEquipmentRoom(person);
                    activityAndUsageReport.recordPersonActivity(person, "Borrowed sport equipment: " + desiredType.getSimpleName());
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Handles random movements and device toggling actions by a person.
     * @param person person performing actions
     */
    private void handleRandomActionsForPerson(Person person) {
        if (random.nextDouble() < 0.2) {
            List<Room> allRooms = house.getAllRooms();
            if (allRooms != null && !allRooms.isEmpty()) {
                Room newRoom = allRooms.get(random.nextInt(allRooms.size()));
                person.moveToRoom(newRoom);
                activityAndUsageReport.recordPersonActivity(person, "Moved to " + newRoom.getName());
                System.out.println(String.format("%s moved to %s.", person.getName(), newRoom.getName()));
            }
        }

        if (person.getCurrentRoom() != null && !person.getCurrentRoom().getDevices().isEmpty()) {
            Device randomDevice = person.getCurrentRoom().getDevices().get(
                    random.nextInt(person.getCurrentRoom().getDevices().size()));

            if (!randomDevice.isBroken() && random.nextDouble() < 0.5) {
                if (randomDevice.isOn()){
                    person.turnOffDevice(randomDevice);
                    activityAndUsageReport.recordPersonActivity(person, "Turned OFF device " + randomDevice.getName());
                } else {
                    person.turnOnDevice(randomDevice);
                    activityAndUsageReport.recordPersonActivity(person, "Turned ON device " + randomDevice.getName());
                }
            }
        }
    }

    /**
     * Returns a random sport equipment type class.
     * @param random random number generator
     * @return class of a sport equipment type
     */
    private Class<? extends SportEquipment> getRandomSportEquipmentType(Random random) {
        int choice = random.nextInt(3);

        return switch (choice) {
            case 0 -> Bike.class;
            case 1 -> Skis.class;
            case 2 -> Ball.class;
            default -> null;
        };
    }

    /**
     * Moves a person to the Garden or Garage room for equipment usage.
     * @param person person to move
     */
    private void moveToEquipmentRoom(Person person) {
        for (Room room : house.getAllRooms()) {
            if ("Garden".equals(room.getName()) || "Garage".equals(room.getName())) {
                person.moveToRoom(room);
                System.out.println(String.format("%s moved to %s to use equipment.", person.getName(), room.getName()));
                return;
            }
        }
    }

    /**
     * Uses and degrades all devices over the tick period.
     * Records device usage and logs any devices that become broken.
     * @param tickHours duration of the tick in hours
     */
    private void useAndDegradeDevices(double tickHours) {
        if (house.getAllDevices() == null) return;

        for (Device device : house.getAllDevices()) {
            device.use(tickHours);
            if (device.isOn()) {
                activityAndUsageReport.recordDeviceUsage(device);
            }
            if (device.isBroken()) {
                logEvent(new DeviceEvent(String.format("%s is broken and needs repair (Durability: %d).", device.getName(), device.getDurability()), EventSeverity.HIGH, device));
            }
        }
    }

    /**
     * Triggers measurement on all sensors in the house.
     */
    private void measureSensors() {
        if (house.getAllSensors() == null) return;
        for (Sensor sensor : house.getAllSensors()) {
            sensor.measureData();
        }
    }

    /**
     * Simulates a random device breakdown by picking a random device that is on and not broken.
     */
    private void simulateRandomBreakdown() {
        List<Device> devices = house.getAllDevices();
        if (devices == null || devices.isEmpty()) return;

        Device randomDevice = devices.get(random.nextInt(devices.size()));

        if (!randomDevice.isBroken() && randomDevice.isOn()) {
            randomDevice.breakDevice();
        }
    }
}