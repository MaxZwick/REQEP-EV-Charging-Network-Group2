@E2
Feature: E2 Manage Charging Points
  As the Owner, I want to manage the Charging Points of my Charging Stations,
  so that Customers find working Charging Points with the Charging Mode they need.

  Background:
    Given the following Charging Stations exist:
      | name                | location                      |
      | Vienna Central      | Vienna, Karlsplatz 1          |
      | Vienna Airport      | Schwechat, Airport Parking P4 |
      | Graz Main Square    | Graz, Hauptplatz 5            |
      | Linz Danube         | Linz, Donaulaende 10          |
      | Salzburg Old Town   | Salzburg, Mirabellplatz 2     |
      | Innsbruck Nordkette | Innsbruck, Rennweg 3          |
      | Klagenfurt Lakeside | Klagenfurt, Lakeside Park 3   |
      | St. Poelten Center  | St. Poelten, Rathausplatz 1   |
      | Bregenz Harbour     | Bregenz, Seestrasse 4         |
      | Eisenstadt Palace   | Eisenstadt, Esterhazyplatz 1  |
    And the following Charging Points exist:
      | chargingStation     | chargingPointId | chargingMode |
      | Vienna Central      | VC-1            | AC           |
      | Vienna Central      | VC-2            | AC           |
      | Vienna Central      | VC-3            | DC           |
      | Vienna Airport      | VA-1            | AC           |
      | Vienna Airport      | VA-2            | DC           |
      | Vienna Airport      | VA-3            | DC           |
      | Vienna Airport      | VA-4            | DC           |
      | Vienna Airport      | VA-5            | AC           |
      | Graz Main Square    | GM-1            | AC           |
      | Graz Main Square    | GM-2            | DC           |
      | Linz Danube         | LD-1            | AC           |
      | Linz Danube         | LD-2            | AC           |
      | Linz Danube         | LD-3            | DC           |
      | Linz Danube         | LD-4            | DC           |
      | Salzburg Old Town   | SO-1            | AC           |
      | Salzburg Old Town   | SO-2            | DC           |
      | Innsbruck Nordkette | IN-1            | AC           |
      | Innsbruck Nordkette | IN-2            | AC           |
      | Innsbruck Nordkette | IN-3            | DC           |
      | Klagenfurt Lakeside | KL-1            | AC           |
      | Klagenfurt Lakeside | KL-2            | DC           |
      | Klagenfurt Lakeside | KL-3            | DC           |
      | Klagenfurt Lakeside | KL-4            | AC           |
      | St. Poelten Center  | SP-1            | AC           |
      | St. Poelten Center  | SP-2            | DC           |
      | Bregenz Harbour     | BH-1            | AC           |
      | Bregenz Harbour     | BH-2            | AC           |
      | Bregenz Harbour     | BH-3            | DC           |
      | Bregenz Harbour     | BH-4            | DC           |
      | Bregenz Harbour     | BH-5            | DC           |
      | Eisenstadt Palace   | EP-1            | AC           |
      | Eisenstadt Palace   | EP-2            | DC           |
      | Eisenstadt Palace   | EP-3            | AC           |

  # US2.1: As the Owner, I want to add a Charging Point with the Charging Mode AC or DC to a Charging Station,
  #        so that Customers can charge there.
  @US2.1
  Scenario: Owner adds an AC Charging Point to a Charging Station
    When the Owner adds the Charging Point "GM-3" with the Charging Mode "AC" to the Charging Station "Graz Main Square"
    Then the Charging Station "Graz Main Square" has 3 Charging Points
    And the Charging Point "GM-3" has the Charging Mode "AC"
    And the Charging Point "GM-3" has the Operating Status "AVAILABLE"

  @US2.1
  Scenario: Owner adds a DC Charging Point to a Charging Station
    When the Owner adds the Charging Point "SO-3" with the Charging Mode "DC" to the Charging Station "Salzburg Old Town"
    Then the Charging Station "Salzburg Old Town" has 3 Charging Points
    And the Charging Point "SO-3" has the Charging Mode "DC"
    And the Charging Point "SO-3" has the Operating Status "AVAILABLE"

  @US2.1
  Scenario: Owner cannot add a sixth Charging Point to a Charging Station
    When the Owner tries to add the Charging Point "VA-6" with the Charging Mode "DC" to the Charging Station "Vienna Airport"
    Then the action is rejected with the message "The Charging Station 'Vienna Airport' already has 5 Charging Points."
    And the Charging Station "Vienna Airport" has 5 Charging Points

  # US2.2: As the Owner, I want to see all Charging Points of a Charging Station,
  #        so that I know what each location offers.
  @US2.2
  Scenario: Owner sees all Charging Points of a Charging Station with Charging Mode and Operating Status
    When the Owner lists the Charging Points of the Charging Station "Vienna Airport"
    Then the list contains 5 Charging Points
    And the list shows the following Charging Points:
      | chargingPointId | chargingMode | operatingStatus |
      | VA-1            | AC           | AVAILABLE       |
      | VA-2            | DC           | AVAILABLE       |
      | VA-3            | DC           | AVAILABLE       |
      | VA-4            | DC           | AVAILABLE       |
      | VA-5            | AC           | AVAILABLE       |

  @US2.2
  Scenario Outline: Every Charging Station has between 2 and 5 Charging Points
    When the Owner lists the Charging Points of the Charging Station "<chargingStation>"
    Then the list contains <count> Charging Points

    Examples:
      | chargingStation     | count |
      | Vienna Central      | 3     |
      | Vienna Airport      | 5     |
      | Graz Main Square    | 2     |
      | Linz Danube         | 4     |
      | Salzburg Old Town   | 2     |
      | Innsbruck Nordkette | 3     |
      | Klagenfurt Lakeside | 4     |
      | St. Poelten Center  | 2     |
      | Bregenz Harbour     | 5     |
      | Eisenstadt Palace   | 3     |

  # US2.3: As the Owner, I want to change the Operating Status of a Charging Point, e.g. when it is broken or repaired,
  #        so that Customers only use working Charging Points.
  @US2.3
  Scenario: Owner marks a broken Charging Point as out of order
    When the Owner sets the Operating Status of the Charging Point "VC-2" to "OUT_OF_ORDER"
    Then the Charging Point "VC-2" has the Operating Status "OUT_OF_ORDER"
    And the Charging Station "Vienna Central" has 3 Charging Points
    And the Charging Station "Vienna Central" has 2 available Charging Points

  @US2.3
  Scenario: Owner marks a repaired Charging Point as available again
    Given the Owner sets the Operating Status of the Charging Point "BH-4" to "OUT_OF_ORDER"
    When the Owner sets the Operating Status of the Charging Point "BH-4" to "AVAILABLE"
    Then the Charging Point "BH-4" has the Operating Status "AVAILABLE"
    And the Charging Station "Bregenz Harbour" has 5 available Charging Points
