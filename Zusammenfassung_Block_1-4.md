# Modul 223 – Lernblatt zu Block 1–4

## 1. Einstieg: Enterprise Application Platform (EAP)

Eine EAP stellt grundlegende Dienste bereit, die Anwendungen auf einem Server
brauchen. Dazu gehören zum Beispiel REST-Endpunkte, Datenbankzugriffe,
Transaktionen und Dependency Injection. Quarkus ist das Framework, das diese
Dienste in diesem Projekt bereitstellt.

Eine Anwendung ist in Aufgabenbereiche gegliedert:

- **Controller:** nimmt Anfragen entgegen und liefert Antworten.
- **Service:** enthält die Anwendungslogik.
- **Repository:** führt Datenbankzugriffe aus.
- **Model/Entity:** beschreibt gespeicherte Daten.
- **DTO:** beschreibt Daten, die über eine API übertragen werden.

## 2. REST-API

Eine REST-API stellt Ressourcen über URLs bereit. Der Client sendet eine
HTTP-Anfrage; der Server verarbeitet sie und antwortet meist mit JSON.

| HTTP-Methode | Typische Verwendung |
|---|---|
| `GET` | Daten abfragen |
| `POST` | neue Daten erstellen |
| `PUT` | vorhandene Daten ändern |
| `DELETE` | Daten löschen |

Beispiel für die Ressource `entries`:

- `GET /entries` – alle Einträge abrufen
- `POST /entries` – einen Eintrag erstellen
- `PUT /entries/5` – Eintrag mit ID 5 ändern
- `DELETE /entries/5` – Eintrag mit ID 5 löschen

Der Statuscode zeigt das Ergebnis an. Häufige Beispiele sind `200` für
erfolgreiche Abfragen, `201` für erstellte Ressourcen, `400` für ungültige
Eingaben und `404`, wenn eine Ressource nicht gefunden wird.

## 3. ORM und Entities

ORM bedeutet **Object-Relational Mapping**. Es verbindet Java-Objekte mit
relationalen Datenbanktabellen. Eine Entity entspricht typischerweise einer
Tabelle; ihre Felder entsprechen Spalten.

In Quarkus kennzeichnen JPA-Annotationen die Zuordnung:

- `@Entity` markiert eine persistierbare Klasse.
- `@Id` markiert den Primärschlüssel.
- `@GeneratedValue` lässt die Datenbank eine ID erzeugen.
- `@ManyToOne` beschreibt eine Beziehung von vielen Datensätzen zu einem.
- `@ManyToMany` beschreibt eine Mehr-zu-Mehr-Beziehung.

Ein Repository kapselt den Datenbankzugriff. Mit Panache lassen sich häufige
Operationen wie Auflisten, Suchen, Speichern und Löschen ohne viel
Boilerplate ausführen.

## 4. Dependency Injection

Dependency Injection (DI) bedeutet, dass ein Objekt seine benötigten
Abhängigkeiten nicht selbst erzeugt. Der Quarkus/CDI-Container erstellt und
verwaltet sie und kann sie zum Beispiel mit `@Inject` bereitstellen.

```text
Controller → Service → Repository → Datenbank
```

So bleiben Komponenten voneinander getrennt. Der Controller muss zum Beispiel
nicht selbst eine Datenbankverbindung erstellen; er erhält den benötigten
Service als Abhängigkeit.

## Zusammenspiel im Punchclock-Projekt

```text
Browser (HTML/JavaScript)
        │ HTTP + JSON
        ▼
REST-Controller
        ▼
DTO ↔ Service ↔ Repository
                  ▼
             Entity / Datenbank
```

Der Browser spricht mit der REST-API, nicht direkt mit der Datenbank. Das DTO
legt fest, welche Daten über die API übertragen werden; die Entity bildet die
persistierten Daten ab.

## Kurz merken

- **REST** beschreibt, wie Clients Ressourcen über HTTP ansprechen.
- **DTO** ist für den Datentransfer; **Entity** ist für die Persistenz.
- **ORM** ordnet Entities und Beziehungen den Datenbanktabellen zu.
- **Repository** greift auf Daten zu; **Service** bündelt Anwendungslogik.
- **Dependency Injection** lässt den Container benötigte Komponenten
  bereitstellen.
