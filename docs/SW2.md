
# Smart Home – Návrh aplikace
## Cíl projektu
Vytvořit virtuální simulaci inteligentního domu, který obsahuje chytrá zařízení, členy domácnosti a systém událostí (eventů).
Aplikace umožní simulovat každodenní fungování domácnosti – používání zařízení, spotřebu energií, opravy, reakce na události atd.

**Funkční požadavky**

**Class Diagram**

**Nefunkční požadavky**

**Design paterny**

**Třídy**
*Hlavní struktura domu*
- House
- Floor
- Room


*Zařízení*
- Device state (enum: ON, OFF, IDLE)
- DeviceFactory (Factory patern)
- Device (abstraktní)
  - TV
  - Dishwasher
  - Fridge
  - Lights
  - Aircondition
  - Stove
  - Thermostat
  - Sensor
    - HeatSensor
    - MotionSensor
    - AirconditionSensor
  - Computer
  - WindowShades

*Sportovní náčiní*
- SportEquipment (abstraktní)
  - Bike
  - Skis
  - Ball

*Bytosti*
- Entity (abstraktní)
    - Person (abstraktní)
      - Adult
      - Child
    - Pet (abstraktní)
      - Cat
      - Dog

*Události*
- Event (abstraktní)
  - priority: EventPriority (LOW, MEDIUM, HIGH, CRITICAL)
  - source: Entity/Device (kdo event vyvolal)
  - timestamp: LocalDateTime
  - isHandled: boolean

  - DeviceEvent (abstraktní) - události ze zařízení
    - DeviceFinishedEvent (zařízení dokončilo úkol)
    
  - SensorEvent (abstraktní) - události ze sensorů
    - HighTemperatureAlert (HeatSensor)
    - FireAlert (HeatSensor - kritická teplota)
    - MotionDetectedEvent (MotionSensor)
    - PoorAirQualityAlert (AirconditionSensor)
    
  - PersonEvent (abstraktní) - události od osob
    - PersonHungryEvent
    
  - PetEvent (abstraktní) - události od zvířat
    - PetHungryEvent
    - PetNeedsWalkEvent (Dog)
    
  - ResourceEvent (abstraktní) - nedostatek zdrojů
    - FridgeEmptyEvent (došlo jídlo)
    - LowPowerEvent (nízká baterie/energie)
    - WaterShortageEvent
    
  - WeatherEvent (abstraktní) - počasí
    - StormApproachingEvent
    - HighWindAlert
    - ExtremeHeatEvent

  - EmergencyEvent
    - PowerOutageEvent
    - WaterLeakEvent
    - FireEmergencyEvent 
    - IntruderAlert

## Vysvětlení architektury
### SmartHomeSystem (Singleton)
- Jediná instance celého systému.
- Spravuje běh simulace, registruje zařízení, osoby, události a reporty.

### DeviceFactory (Factory Method)
- Vytváří objekty zařízení podle typu (např. "TV" → new Television()).

### DeviceState (State)
- Umožňuje měnit chování zařízení podle stavu:
- OnState – zařízení funguje
- OffState – zařízení neaktivní
- IdleState – zařízení nic nedělá

### Observer (pro senzory)
- Sensor sleduje okolí.
- Při změně vyvolá notifyObservers(), což aktivuje reakce systému.

### Iterator
- Použit při generování HouseConfigurationReport pro průchod strukturou domu (patra → místnosti → zařízení).

### Chain of Responsibility
- Při vzniku Event systém volá řetězec zpracovatelů (např. máma → táta → zařízení).
- Každý handler může rozhodnout, zda událost řeší, nebo ji předá dál.



 