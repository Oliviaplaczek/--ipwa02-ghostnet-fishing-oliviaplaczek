# Ghost Net Fishing 🌊

Web-Anwendung zum Melden und Bergen herrenloser Fischernetze ("Geisternetze").
Fallstudie zum Kurs **IPWA02-01 – Programmierung von industriellen
Informationssystemen mit Java EE** (IU Internationale Hochschule).

## Technologie-Stack

- Java 17
- Spring Boot 3.2 (Spring MVC, Spring Beans)
- Spring Data JPA + Hibernate (JPA-Provider)
- Thymeleaf (View-Layer)
- H2 In-Memory-Datenbank
- Bootstrap 5 + Leaflet.js (Frontend, via CDN)
- Maven (Build)

> Die Aufgabenstellung erlaubt ausdrücklich Spring/Spring Boot als Alternative
> zu JSF mit CDI-Beans.

## Schnellstart

Voraussetzung: JDK 17 und Maven (oder eine IDE mit Spring-Boot-Unterstützung).

```bash
mvn spring-boot:run
```

Anschließend im Browser öffnen:

- Anwendung: <http://localhost:8081/>
- H2-Konsole: <http://localhost:8081/h2-console>
  (JDBC-URL: `jdbc:h2:mem:ghostnetdb`, Benutzer `sa`, kein Passwort)

Die Datenbank ist In-Memory: Beim Start werden über `DataInitializer`
7 Beispiel-Geisternetze geladen, beim Beenden werden alle Daten verworfen.

## Architektur (Schichtenmodell)

```
Controller  ── nimmt HTTP-Anfragen entgegen, befüllt das Model, wählt die View
   │
Service     ── Geschäftslogik (u. a. erlaubte Status-Übergänge)
   │
Repository  ── Datenzugriff via Spring Data JPA
   │
Model       ── JPA-Entitäten
```

Paketübersicht unter `de.ghostnet.fishing`:

| Paket         | Inhalt                                                        |
|---------------|---------------------------------------------------------------|
| `model`       | Entitäten `Person` (abstrakt), `MeldendePerson`, `BergendePerson`, `Geisternetz` + Enums `StatusTyp`, `GroesseTyp` |
| `repository`  | Spring-Data-JPA-Repositories                                  |
| `service`     | `GeisternetzService`, `PersonService`                         |
| `controller`  | `GeisternetzController`, `BergendePersonController`           |
| `dto`         | Formular-Objekte (`NetzMeldenForm`, `BergungForm`) + `MapMarker` |
| `config`      | `DataInitializer` (Beispieldaten)                             |

## Datenmodell

- **Person** (abstrakt) – `name`, `telefonnummer`
  - **MeldendePerson** – Flag `anonym` (dann ohne Kontaktdaten)
  - **BergendePerson** – `@OneToMany` zu `Geisternetz`
- **Geisternetz** – `latitude`, `longitude`, `groesse` (Enum), `status` (Enum),
  `@ManyToOne` zur zuständigen `BergendePerson` (max. 1) und zur meldenden Person.

### Designentscheidungen

- **`@Inheritance(JOINED)`** für die Person-Hierarchie: erzeugt ein normalisiertes
  Schema (Tabellen `person`, `meldende_person`, `bergende_person`), das die
  Vererbung im ER-Diagramm sichtbar macht. Alternative wäre `SINGLE_TABLE`
  (eine Tabelle + Diskriminatorspalte, performanter, aber weniger anschaulich).
- **Programmatische Beispieldaten** über einen `CommandLineRunner` statt `data.sql`,
  da manuell vergebene IDs bei `JOINED` + `GenerationType.IDENTITY` mit dem
  Identity-Zähler von Hibernate kollidieren würden.
- **Status-Übergänge** sind nur in eine Richtung erlaubt und in
  `GeisternetzService` gekapselt: `GEMELDET → BERGUNG_BEVORSTEHEND → GEBORGEN`.
  Da eine Bergung nur im Status `GEMELDET` eingetragen werden kann, ist
  automatisch sichergestellt, dass jedes Netz höchstens einer bergenden Person
  zugeordnet wird.

## Umgesetzte User Stories (5 von 7)

| # | Priorität | User Story | Umsetzung |
|---|-----------|-----------|-----------|
| 1 | MUST  | Geisternetz (anonym) melden            | `GET/POST /melden` |
| 2 | MUST  | Für die Bergung eines Netzes eintragen | `GET/POST /netze/{id}/bergen` |
| 3 | MUST  | Offene (noch zu bergende) Netze sehen  | `GET /netze` |
| 4 | MUST  | Netz als geborgen melden               | `GET /netze/{id}/abschliessen`, `POST /netze/{id}/geborgen` |
| 5 | COULD | Offene Netze auf einer Weltkarte sehen | `GET /` (Leaflet) |

Nicht umgesetzt (COULD): Übersicht/Umverteilung anderer Berger sowie das Melden
als "verschollen" – `VERSCHOLLEN` ist im Datenmodell aber bereits vorgesehen.

## Hinweise

- Die Validierung erfolgt per Bean Validation (`@NotNull`, `@NotBlank`,
  `@DecimalMin/Max`); die bedingte Namenspflicht (nur bei nicht-anonymer
  Meldung) wird zusätzlich im Controller geprüft.
- Das UI ist bewusst pragmatisch/funktional gehalten (Bootstrap 5), wie für
  einen Prototyp gefordert.
