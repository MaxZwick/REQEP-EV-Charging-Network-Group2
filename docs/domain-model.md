# Domain Model – EV Charging Network (Group 2)

UML class diagram of the domain model from FA5, as Mermaid.
The source of truth is the Modelio project `EVChargingNetwork_Group2`
(diagram "Domain Model - EV Charging Network"). Operation signatures are hidden for readability,
as in the Modelio diagram.

> IntelliJ: enable the preview under *Settings → Languages & Frameworks → Markdown → Mermaid*.
> GitHub renders the diagram directly.

```mermaid
classDiagram
    direction TB

    %% ---------- Entry point ----------
    class Main {
        +main()$
    }

    %% ---------- Management classes ----------
    class ChargingStationManager {
        +createChargingStation()
        +getChargingStation()
        +getChargingStations()
        +removeChargingStation()
        +addChargingPoint()
        +setOperatingStatus()
        +updatePriceList()
        +getNetworkStatus()
    }
    class ChargingSessionManager {
        +startChargingSession()
        +endChargingSession()
        +getActiveChargingSessions()
    }
    class CustomerManager {
        +registerCustomer()
        +getCustomer()
        +getCustomers()
        +topUp()
    }

    %% ---------- Business classes ----------
    class ChargingStation {
        -String name
        -String location
        +addChargingPoint()
        +removeChargingPoint()
        +getChargingPoint()
        +getChargingPoints()
        +getAvailableChargingPoints()
        +setPriceList()
        +getPriceList()
    }
    class PriceList {
        -float energyPriceAC
        -float energyPriceDC
        -float parkingPriceAC
        -float parkingPriceDC
        -Date validFrom
        +getEnergyPrice()
        +getParkingPrice()
    }
    class ChargingSession {
        -Date startTime
        -Date endTime
        -float chargedEnergy
        -int chargingDuration
        -float chargingCosts
        +end()
        +calculateChargingCosts()
        +isActive()
        +getAmount()
    }
    class Customer {
        -String customerId
        -String name
        -String email
        +getCustomerAccount()
    }
    class ChargingPoint {
        -String chargingPointId
        -ChargingMode chargingMode
        -OperatingStatus operatingStatus
        +setOperatingStatus()
        +isAvailable()
    }
    class CustomerAccount {
        -float balance
        +topUp()
        +hasSufficientBalance()
        +deductChargingCosts()
        +getTransactionHistory()
    }
    class Transaction {
        <<abstract>>
        -String transactionId
        -Date timestamp
        +getAmount()*
    }
    class TopUp {
        -float amount
        +getAmount()
    }

    %% ---------- Enumerations ----------
    class ChargingMode {
        <<enumeration>>
        AC
        DC
    }
    class OperatingStatus {
        <<enumeration>>
        AVAILABLE
        OCCUPIED
        OUT_OF_ORDER
    }

    %% ---------- Associations (Main -> managers) ----------
    Main "1" --> "1" ChargingStationManager : chargingStationManager
    Main "1" --> "1" ChargingSessionManager : chargingSessionManager
    Main "1" --> "1" CustomerManager : customerManager

    %% ---------- Aggregations (managers hold business objects) ----------
    ChargingStationManager "1" o-- "0..*" ChargingStation : chargingStations
    ChargingSessionManager "1" o-- "0..*" ChargingSession : activeChargingSessions
    CustomerManager "1" o-- "0..*" Customer : customers

    %% ---------- Compositions ----------
    ChargingStation "1" *-- "1" PriceList : priceList
    ChargingStation "1" *-- "2..5" ChargingPoint : chargingPoints
    Customer "1" *-- "1" CustomerAccount : customerAccount
    CustomerAccount "1" *-- "0..*" Transaction : transactionHistory

    %% ---------- Associations ----------
    ChargingSession "0..*" --> "1" PriceList : appliedPriceList
    ChargingSession "0..*" --> "1" ChargingPoint : chargingPoint

    %% ---------- Generalizations ----------
    Transaction <|-- ChargingSession
    Transaction <|-- TopUp
```

## Relationship overview

| Type | From (whole / source) | To (part / target) | Multiplicity | Role |
|---|---|---|---|---|
| Composition | ChargingStation | ChargingPoint | 1 – 2..5 | chargingPoints |
| Composition | ChargingStation | PriceList | 1 – 1 | priceList |
| Composition | Customer | CustomerAccount | 1 – 1 | customerAccount |
| Composition | CustomerAccount | Transaction | 1 – 0..* | transactionHistory |
| Aggregation | ChargingStationManager | ChargingStation | 1 – 0..* | chargingStations |
| Aggregation | CustomerManager | Customer | 1 – 0..* | customers |
| Aggregation | ChargingSessionManager | ChargingSession | 1 – 0..* | activeChargingSessions |
| Association | ChargingSession | ChargingPoint | 0..* – 1 | chargingPoint |
| Association | ChargingSession | PriceList | 0..* – 1 | appliedPriceList |
| Association | Main | ChargingStationManager / CustomerManager / ChargingSessionManager | 1 – 1 | one per manager |
| Generalization | TopUp, ChargingSession | Transaction (abstract) | – | – |

Enumerations `ChargingMode` and `OperatingStatus` are used as attribute types of `ChargingPoint`
(and as parameter types in `PriceList` and `ChargingStationManager`).
