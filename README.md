# Smart Home Simulation – OMO Project

Tento projekt představuje komplexní simulaci **chytré domácnosti**, vytvořenou jako semestrální práci pro předmět **OMO (Objektové modelování)** na FEL ČVUT.
Aplikace simuluje dynamický ekosystém zahrnující členy domácnosti, domácí mazlíčky, senzory reagující na počasí a inteligentní spotřebiče s vlastní logikou opotřebení a spotřeby.

---

## Rozcestník
1. [Cíl](#cíl)
2. [Architektura a Návrhové vzory](#architektura-a-design-patterny)
    - [Creational Patterns (Vytváření)](#creational-patterns-vytváření)
    - [Behavioral Patterns (Chování)](#behavioral-patterns-chování)
    - [Structural Patterns (Strukturální)](#structural-patterns-strukturální)
3. [Struktura Systému](#struktura-systému)
4. [Reporting (Výstupy simulace)](#reporting)
5. [Logika Automatizace](#logika-automatizace)
6. [Technická specifikace a instalace](#technická-specifikace-a-instalace)

---

## Cíl

Cílem projektu je demonstrovat schopnost návrhu rozsáhlého objektového systému s využitím pokročilých **návrhových vzorů**. Simulace neběží jen jako statický výpis, ale jako živý organismus, kde:
- Zařízení se reálně opotřebovávají úměrně času používání.
- Entity (lidé) mají autonomní rozhodování na základě svého stavu.
- Systém dokáže sám řešit krizové situace (poruchy, extrémní počasí).

---

## Architektura a Design Patterny

Projekt je postaven na principech čistého kódu a využívá tyto klíčové vzory:

### Creational Patterns (Vytváření)
- **Singleton (`SmartHomeSystem`):** Zajišťuje, že v celém běhu existuje právě jedna řídící jednotka, která drží stav simulace.
- **Factory Method (`DeviceFactory`, `SensorFactory`, `SportEquipmentFactory`):** Centralizuje vytváření objektů. Místnosti neví, jak se vyrábí "Klimatizace", pouze o ni požádají továrnu.

### Behavioral Patterns (Chování)
- **Observer:** Senzory (teplo, vítr, déšť) jsou subjekty, které informují `SmartHomeSystem` (pozorovatel) o změnách. To umožňuje okamžitou reakci automatizace.
- **State (`PersonState`, `DeviceState`):** Klíčový vzor pro dynamické chování entit.
    - U **osob** rozlišuje kompetence (Dospělý vs. Dítě).
    - U **zařízení** hlídá životní cyklus (ON, OFF, BROKEN). 
- **Chain of Responsibility:** Události (Events) probublávají řetězcem handlerů. Kritická chyba je zpracována prioritně před informativní zprávou o zapnutí TV.
- **Visitor (`TextFileReportVisitor`):** Umožňuje přidávat nové typy reportů bez nutnosti zasahovat do tříd `House`, `Room` nebo `Device`.

### Structural Patterns (Strukturální)
- **Object Pool (`SportEquipmentPool`):** Efektivní správa sdílených prostředků. Entity si objekty nepouští do paměti navždy, ale půjčují si je a vrací.

---

## Struktura Systému

### Balíčky:
- `cz.cvut.fel.omo.service`: Hlavní mozek simulace a správa ticků.
- `cz.cvut.fel.omo.model.house`: Fyzická struktura (Patra, místnosti).
- `cz.cvut.fel.omo.model.device`: Logika spotřebičů (stavy: ON, OFF, BROKEN).
- `cz.cvut.fel.omo.model.entity`: Lidé a zvířata (logika pohybu a interakcí).
- `cz.cvut.fel.omo.model.event`: Systém logování a hierarchie závažnosti událostí.

---

## Reporting

Systém po ukončení běhu generuje 4 klíčové reporty do složky `/reports`:

1.  **House Configuration Report:** Přesný "snapshot" domu na začátku (seznam všech entit, technologií, pater a místností).
2.  **Event Report:** Kompletní časová osa všeho, co se v domě stalo (včetně automatizací vyvolaných senzory).
3.  **Activity and Usage Report:** Detailní analýza, kdo co dělal, kolikrát byla zapnuta která TV a jak dlouho lidé sportovali.
4.  **Consumption Report:** Finanční a energetické vyhodnocení. Výpočet spotřeby elektřiny a statistika opotřebení jednotlivých zařízení.

---

## Logika Automatizace

Systém obsahuje předdefinované scénáře, které běží na pozadí každého tiku:
- **Teplotní ochrana:** Teplota > 30°C aktivuje AC ve všech místnostech, kde je dostupná.
- **Bezpečnostní protokol (Vítr):** Rychlost větru > 30 km/h vyvolá okamžité zatažení venkovních žaluzií.
- **Detekce deště:** Senzor deště při naměření hodnot > 5.0 automaticky chrání interiér uzavřením stínící techniky.

---

## Technická specifikace a instalace

### Požadavky:
- **Java 21** 
- **Maven** 
- **Lombok** 

### Sestavení a spuštění:
```bash
    # Klonování repozitáře
    git clone [https://github.com/vash_nick/omo-smart-home.git](https://github.com/vash_nick/omo-smart-home.git)
    
    # Build projektu
    mvn clean install
    
    # Spuštění hlavní simulace
    mvn exec:java -DmainClass="cz.cvut.fel.omo.Main"
```