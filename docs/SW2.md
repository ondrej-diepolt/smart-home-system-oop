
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




 