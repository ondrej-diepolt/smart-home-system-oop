
# Smart Home – Návrh aplikace
## Cíl projektu
Vytvořit virtuální simulaci inteligentního domu, který obsahuje chytrá zařízení, členy domácnosti a systém událostí (eventů).
Aplikace umožní simulovat každodenní fungování domácnosti – používání zařízení, spotřebu energií, opravy, reakce na události atd.

**Funkční požadavky**

# Popis funkčních požadavků

## 1. Struktura domu a zařízení

**1: Hierarchie prostoru**
- Systém implementuje hierarchii: `House` → `Floor` → `Room` → `Device/Sensor`
- Každé zařízení je lokalizováno v konkrétní místnosti a patře

**2: Typy zařízení**
- 9 typů spotřebičů: TV, Dishwasher, Washer, Fridge, Lights, AirConditioner, Stove, Thermostat, WindowShade
- 4 typy senzorů: WindSensor, TemperatureSensor, HeatSensor, RainSensor
- Vytváření pomocí `DeviceFactory` (Factory pattern)

**3: Stavy zařízení**
- Každé zařízení má stav: `OnState`, `OffState`, `BrokenState` (State pattern)
- Pouze v ON stavu může zařízení fungovat a spotřebovávat energii
- Přechody: OFF ↔ ON, ANY → BROKEN, BROKEN → OFF (oprava)

## 2. Členové domácnosti

**4: Osoby a oprávnění**
- `Person` - základní abstraktní třída s věkem
- `Child` - dědí z Person, omezená oprávnění
- `Adult` - dědí z Person, plný přístup ke všem zařízením

## 3. Události a jejich zpracování

**5: Systém událostí**
- Tři typy: `TimeEvent`, `DeviceEvent`, `PersonEvent`
- Pět úrovní závažnosti: CRITICAL, HIGH, MEDIUM, LOW, INFO
- `Chain of Responsibility` pattern pro odbavování událostí

## 4. Sportovní aktivity

**6: Sportovní náčiní**
- Tři typy: `Ball`, `Bike`, `Skis`
- `SportEquipmentPool` - Object Pool pattern pro správu sdíleného náčiní
- Vytváření pomocí factory tříd (BallFactory, BikeFactory, SkisFactory)

**7: Poměr aktivit**
- Rodina tráví 50% času se spotřebiči, 50% sportem
- Pokud není zařízení/náčiní dostupné, osoba čeká

## 5. Řízení a monitorování

**8: Centrální systém**
- `SmartHomeSystem` - Singleton řídící celou simulaci
- Observer pattern - sledování změn v zařízeních a senzorech
- Řízení událostí, generování reportů

**9: Reportování**
- Visitor pattern pro procházení hierarchie domu
- Čtyři typy reportů:
  - `HouseConfigurationReport` - struktura domu a zařízení
  - `EventReport` - události seskupené podle typu a závažnosti
  - `ActivityAndUsageReport` - statistiky používání zařízení osobami
  - `ConsumptionReport` - spotřeba energie, vody, plynu

## 6. Bonusové funkcionalit

**10: Životnost a opravy**
- Zařízení mají životnost, která klesá s použitím
- Po dosažení nuly přechod do BROKEN stavu
- Pouze Adult může opravovat

**Class Diagram**
![classDiagram](./cl.png)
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
    - Pet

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

 