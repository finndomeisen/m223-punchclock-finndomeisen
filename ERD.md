# ERD – Zeiteinträge mit Kategorien und Tags

```mermaid
erDiagram
    CATEGORY o|--o{ ENTRY : categorizes
    ENTRY ||--o{ ENTRY_TAG : has
    TAG ||--o{ ENTRY_TAG : labels

    ENTRY {
        BIGINT id PK
        DATETIME checkIn
        DATETIME checkOut
        BIGINT categoryId FK "nullable"
    }

    CATEGORY {
        BIGINT id PK
        VARCHAR title
    }

    TAG {
        BIGINT id PK
        VARCHAR title
    }

    ENTRY_TAG {
        BIGINT entryId PK, FK
        BIGINT tagId PK, FK
    }
```

`categoryId` ist optional: Ein Entry kann ohne Kategorie bestehen. Die
Verbindungstabelle `ENTRY_TAG` bildet die Mehr-zu-Mehr-Beziehung zwischen
Entries und Tags ab. Ein Eintrag in dieser Tabelle verbindet genau einen Entry
mit genau einem Tag; die Kombination aus `entryId` und `tagId` ist eindeutig.
