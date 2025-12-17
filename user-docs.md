# Smart Home Simulation – User Documentation

Tato simulace modeluje život v inteligentním vícepodlažním domě. Systém sleduje interakce mezi obyvateli (lidmi i zvířaty), chytrými zařízeními a okolním prostředím. Cílem je demonstrovat automatizaci, správu událostí a efektivitu domácnosti v reálném čase.

---

## Průběh Simulace

Simulace běží v tzv. **ticích** (časových jednotkách). Každý tik představuje v domě jednu hodinu.

### Hlavní smyčka simulace:
1. **Aktualizace senzorů:** Senzory měří okolní vlivy (teplota, vítr, déšť).
2. **Automatizace:** Systém (`SmartHomeSystem`) reaguje na senzory (např. zavře žaluzie při silném větru).
3. **Akce entit:**
    - **Osoby:** Rozhodují se, zda budou sportovat, používat zařízení nebo zda musí něco opravit.
    - **Zvířata:** Náhodně se pohybují po domě nebo odpočívají.
4. **Degradace a Spotřeba:** Zařízení spotřebovávají energii a jejich mechanické části se opotřebovávají (**Durability**).
5. **Generování událostí:** Může dojít k náhodné poruše zařízení nebo jiné nepředvídatelné události.
6. **Zpracování událostí:** Fronta událostí je odbavována podle priority dospělými členy domácnosti.

---

## Entity v domě

### Osoby (Lidé)
Lidé jsou řízeni stavovým vzorem (**State pattern**), který definuje jejich možnosti:
- **Dospělý (Adult):** Má plná oprávnění. Může používat všechna zařízení a jako jediný může **opravovat rozbité spotřebiče**.
- **Dítě (Child):** Může používat pouze běžná zařízení, ale nemůže provádět opravy ani manipulovat s nebezpečnými prvky.

### Zvířata (Pets)
- Zvířata jsou entity. Pohybují se mezi místnostmi a interagují s prostředím. Nemohou však vědomě ovládat elektroniku.

---

## Přehled zařízení

Každé zařízení v domě má tři základní stavy:
- **ON:** Zařízení je aktivní a plní svou funkci (spotřebovává energii, klesá životnost).
- **OFF:** Zařízení je vypnuté (nulová spotřeba).
- **BROKEN:** Zařízení je nefunkční. Vyžaduje zásah dospělé osoby a vygenerovalo událost opravy.

### Klíčové spotřebiče:
- **Klimatizace (AC):** Automaticky spínána systémem, pokud venkovní teplota překročí 30 °C.
- **Žaluzie (Záclony):** Inteligentní ochrana oken. Zatahují se automaticky při silném větru nebo dešti.
- **Domácí spotřebiče (Myčka, Pračka, Sporák):** Používány lidmi pro denní potřeby. Mají vysokou míru opotřebení.
- **Zábava (TV):** Zařízení s nízkou spotřebou, využívaná pro volnočasové aktivity entit.

---

## Správa událostí (Events)

Události jsou srdcem simulace a jsou zpracovávány pomocí **Chain of Responsibility**.

### Úrovně závažnosti (Severity):
- **CRITICAL / HIGH:** Např. prasklé potrubí nebo kritická porucha lednice. Tyto události mají v simulaci absolutní přednost.
- **INFO:** Informační výpisy o běžném provozu (např. "Otec začal sledovat TV").

### Proces opravy:
Pokud se zařízení přepne do stavu `BROKEN`, systém vygeneruje událost. První dostupná dospělá osoba v domě událost přijme, přesune se do dané místnosti a provede opravu, čímž obnoví životnost (**durability**) zařízení.

---

## Sportovní vybavení

Obyvatelé domu mohou využívat sportovní náčiní uložené ve společném poolu (**SportEquipmentPool**):
- **Kola, Lyže, Míče.**
- Pokud si osoba vybere sportovní aktivitu, "vypůjčí" si předmět z poolu.
- Po skončení aktivity je předmět vrácen zpět a je k dispozici ostatním.

---

## Výstupní reporty

Po skončení simulace systém vygeneruje 4 podrobné reporty ve formátu `.txt`:

### 1. House Configuration Report
Detailní výpis počátečního stavu. Ukazuje hierarchii pater, místností a seznam všech lidí, zvířat a zařízení na jejich startovních pozicích.

### 2. Event Report
Historie všech incidentů v domě. Dozvíte se, v jakém tiku událost vznikla, jak byla závažná a kdo ji vyřešil.

### 3. Activity & Usage Report
Statistika využití. U každé osoby je vypsán seznam aktivit (např. "Otec: 5x TV, 2x Oprava myčky, 1x Kolo"). U zařízení je vidět počet cyklů.

### 4. Consumption Report
Ekonomický přehled. Obsahuje sumární spotřebu elektřiny a vody pro každé zařízení a celkový účet za provoz domácnosti během simulace. Také zobrazuje aktuální míru opotřebení u všech strojů.

---

## Výchozí Konfigurace (Příklad)

Simulace je standardně nastavena na dům s:
- **2 patry** a **6 místnostmi** (včetně zahrady).
- **Obyvateli:** Otec, Matka, 2 Děti, Pes a Kočka.
- **Vybavením:** Kompletní sada chytrých senzorů a 15+ spotřebičů.