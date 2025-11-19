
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
- SmartHomeSystem
- House
- Floor
- Room


*Zařízení*
- Device state (enum: ON, OFF, IDLE)
- DeviceFactory (Factory patern)
- Device (abstraktní)
  - TV
  - Dishwasher
  - Washer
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

*Report*
- Report (abstraktní)
- HouseConfigurationReportVisitor
- EventReportVisitor
- ActivityAndUsageReportVisitor
- ConsumptionReportVisitor

*Observer*
- Observer (interface)
- Observable (abstraktní)

*Události*
- Event (abstraktní)
  - priority: EventPriorityEnum (LOW, MEDIUM, HIGH, CRITICAL)
  - source: Entity/Device (kdo event vyvolal)
  -

## Vysvětlení architektury
### SmartHomeSystem (Singleton)
- Jediná instance celého systému.
- Spravuje běh simulace, registruje zařízení, osoby, události a reporty.

### SportEquipmentFactory (Factory Method)
- Vytváří objekty SportEquipment podle typu.

### DeviceFactory (Factory Method)
- Vytváří objekty zařízení podle typu.

### DeviceState (State)
- Umožňuje měnit chování zařízení podle stavu:
- OnState – zařízení funguje
- OffState – zařízení neaktivní
- BrokenState – zařízení je rozbité

### PersonState (State)
- Umožňuje měnit přechod z dítěte na dospělého:

### Observer (pro senzory)
- Sensor sleduje okolí.
- Při změně vyvolá notifyObservers(), což aktivuje reakce systému.

### Iterator
- Použit při generování HouseConfigurationReport pro průchod strukturou domu (patra → místnosti → zařízení).

### Chain of Responsibility
- Při vzniku Event systém volá řetězec zpracovatelů (např. máma → táta → zařízení).
- Každý handler může rozhodnout, zda událost řeší, nebo ji předá dál.

### Visitor (pro generování reportů)
- Umožňuje procházet strukturu domu (House → Floor → Room → Device → Person) a sbírat data bez změny existujících tříd.
- Každý typ reportu je implementován jako samostatný Visitor.
- ReportVisitor visituje jednotlivé části domu a generuje výsledný textový soubor.

### Object Pool (pro sportovní náčiní)
- Spravuje omezený počet zdrojů (5 kusů sportovního náčiní)

 