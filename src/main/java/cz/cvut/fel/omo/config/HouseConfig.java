package cz.cvut.fel.omo.config;

import cz.cvut.fel.omo.model.device.factory.DeviceFactory;
import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.entity.Person;
import cz.cvut.fel.omo.model.entity.Pet;
import cz.cvut.fel.omo.model.entity.state.AdultState;
import cz.cvut.fel.omo.model.entity.state.ChildState;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.sensor.factory.SensorFactory;
import cz.cvut.fel.omo.model.sensor.factory.SensorType;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import cz.cvut.fel.omo.model.sports_equipment.factory.BallFactory;
import cz.cvut.fel.omo.model.sports_equipment.factory.BikeFactory;
import cz.cvut.fel.omo.model.sports_equipment.factory.SkisFactory;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;

/**
 * Configuration class responsible for creating and initializing
 * a default {@link House} instance.
 * <p>
 * The configuration includes:
 * <ul>
 *     <li>House structure (floors and rooms)</li>
 *     <li>Devices and sensors using factory patterns</li>
 *     <li>Living entities (persons and pets) with state pattern</li>
 *     <li>Sport equipment and shared equipment pool</li>
 * </ul>
 */
public class HouseConfig {

    /**
     * Creates and configures a fully initialized house instance.
     * <p>
     * The method sets up rooms, assigns devices and sensors,
     * creates persons and pets with their initial states,
     * initializes sport equipment and assigns it to both rooms
     * and a shared equipment pool.
     *
     * @return configured {@link House} instance with all entities,
     *         rooms, devices, sensors and sport equipment
     */
    public static House configHouse(){
        // Rooms
        Room livingRoom = new Room("Living Room");
        Room kitchen = new Room("Kitchen");
        Room bedroom1 = new Room("Bedroom 1");
        Room bedroom2 = new Room("Bedroom 2");
        Room bathroom = new Room("Bathroom");
        Room garden = new Room("Garden");

        // Devices and Sensors
        livingRoom.getDevices().add(DeviceFactory.createDevice(DeviceType.TV).setRoom(livingRoom));
        livingRoom.getDevices().add(DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER).setRoom(livingRoom));
        livingRoom.getDevices().add(DeviceFactory.createDevice(DeviceType.LIGHTS).setRoom(livingRoom));
        livingRoom.getDevices().add(DeviceFactory.createDevice(DeviceType.THERMOSTAT).setRoom(livingRoom));
        livingRoom.getDevices().add(DeviceFactory.createDevice(DeviceType.WINDOW_SHADE).setRoom(livingRoom));

        kitchen.getDevices().add(DeviceFactory.createDevice(DeviceType.LIGHTS).setRoom(kitchen));
        kitchen.getDevices().add(DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER).setRoom(kitchen));
        kitchen.getDevices().add(DeviceFactory.createDevice(DeviceType.DISHWASHER).setRoom(kitchen));
        kitchen.getDevices().add(DeviceFactory.createDevice(DeviceType.STOVE).setRoom(kitchen));

        bedroom1.getDevices().add(DeviceFactory.createDevice(DeviceType.LIGHTS).setRoom(bedroom1));
        bedroom1.getDevices().add(DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER).setRoom(bedroom1));
        bedroom1.getDevices().add(DeviceFactory.createDevice(DeviceType.WINDOW_SHADE).setRoom(bedroom1));
        bedroom1.getDevices().add(DeviceFactory.createDevice(DeviceType.TV).setRoom(bedroom1));

        bedroom2.getDevices().add(DeviceFactory.createDevice(DeviceType.LIGHTS).setRoom(bedroom2));
        bedroom2.getDevices().add(DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER).setRoom(bedroom2));
        bedroom2.getDevices().add(DeviceFactory.createDevice(DeviceType.WINDOW_SHADE).setRoom(bedroom2));

        bathroom.getDevices().add(DeviceFactory.createDevice(DeviceType.LIGHTS).setRoom(bathroom));
        bathroom.getDevices().add(DeviceFactory.createDevice(DeviceType.WASHER).setRoom(bedroom1));
        bathroom.getDevices().add(DeviceFactory.createDevice(DeviceType.WINDOW_SHADE).setRoom(bedroom1));
        bathroom.getDevices().add(DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER).setRoom(bedroom1));

        garden.getDevices().add(DeviceFactory.createDevice(DeviceType.LIGHTS).setRoom(garden));
        garden.getSensors().add(SensorFactory.createSensor(SensorType.RAIN));
        garden.getSensors().add(SensorFactory.createSensor(SensorType.TEMPERATURE));
        garden.getSensors().add(SensorFactory.createSensor(SensorType.WIND));

        // Sport Equipment
        SportEquipmentPool sportPool = new SportEquipmentPool();
        BikeFactory bikeFactory = new BikeFactory();
        BallFactory ballFactory = new BallFactory();
        SkisFactory skisFactory = new SkisFactory();

        SportEquipment bike1 = bikeFactory.create();
        SportEquipment ball1 = ballFactory.create();
        SportEquipment skis1 = skisFactory.create();
        SportEquipment bike2 = bikeFactory.create();
        SportEquipment bike3 = bikeFactory.create();

        garden.addSportEquipment(bike1);
        garden.addSportEquipment(ball1);
        garden.addSportEquipment(skis1);
        garden.addSportEquipment(bike2);
        garden.addSportEquipment(bike3);

        sportPool.addEquipment(bike1);
        sportPool.addEquipment(ball1);
        sportPool.addEquipment(skis1);
        sportPool.addEquipment(bike2);
        sportPool.addEquipment(bike3);

        // Entities
        Person father = new Person("Father", new AdultState());
        father.setCurrentRoom(kitchen);

        Person mother = new Person("Mother", new AdultState());
        mother.setCurrentRoom(livingRoom);

        Person child1 = new Person("Child1", new ChildState());
        child1.setCurrentRoom(bedroom1);

        Person child2 = new Person("Child2", new ChildState());
        child2.setCurrentRoom(bedroom2);

        Pet dog = new Pet("Dog", "Dog");
        dog.setCurrentRoom(garden);

        Pet cat = new Pet("Cat", "Cat");
        cat.setCurrentRoom(kitchen);

        kitchen.getLivingEntities().add(father);
        kitchen.getLivingEntities().add(cat);
        livingRoom.getLivingEntities().add(mother);
        bedroom1.getLivingEntities().add(child1);
        bedroom2.getLivingEntities().add(child2);
        garden.getLivingEntities().add(dog);


        // Floors
        Floor floor0 = new Floor(0);
        floor0.addRoom(garden);
        floor0.addRoom(kitchen);
        floor0.addRoom(livingRoom);

        Floor floor1 = new Floor(1);
        floor1.addRoom(bathroom);
        floor1.addRoom(bedroom1);
        floor1.addRoom(bedroom2);

        // House
        House house = new House("ulice Prazska 15, Praha");
        house.addFloor(floor0);
        house.addFloor(floor1);

        house.addEntity(father);
        house.addEntity(mother);
        house.addEntity(child1);
        house.addEntity(child2);
        house.addEntity(dog);
        house.addEntity(cat);
        house.setSportEquipmentPool(sportPool);


        return house;
    }
}
