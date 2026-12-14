# UML-диаграммы (вариант 1)

## Singleton — Config
```mermaid
classDiagram
    class Config {
        -static Config instance
        -String divisionName
        -Config()
        +static getInstance() Config
        +getDivisionName() String
    }
    Config --> Config : instance
```

## Factory — StationFactory
```mermaid
classDiagram
    class StationFactory {
        +static create(type: StationType, name: String) Station
    }
    class Station {
        -String name
        -StationType type
        -int tracks
        +getName() String
        +getType() StationType
        +getTracks() int
    }
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
    }
    StationFactory ..> Station : creates
    StationFactory ..> StationType : uses
    Station --> StationType
```

## Strategy — ReportPrinter / ReportFormat (рефакторинг)
```mermaid
classDiagram
    class ReportFormat {
        <<interface>>
        +format(stations: List~Station~) String
    }
    class TextFormat {
        +format(stations) String
    }
    class CsvFormat {
        +format(stations) String
    }
    class HtmlFormat {
        +format(stations) String
    }
    class MarkdownFormat {
        +format(stations) String
    }
    class ReportPrinter {
        -Map~String, ReportFormat~ formats
        +print(stations, format: String) String
    }
    ReportFormat <|.. TextFormat
    ReportFormat <|.. CsvFormat
    ReportFormat <|.. HtmlFormat
    ReportFormat <|.. MarkdownFormat
    ReportPrinter o--> ReportFormat : selects by key
```
