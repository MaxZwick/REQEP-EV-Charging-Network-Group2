@E1
Feature: E1 Manage Charging Stations
  As the Owner, I want to manage my Charging Stations,
  so that my EV Charging Network has the locations my Customers need.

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

  # US1.1: As the Owner, I want to create a new Charging Station with a name and a location,
  #        so that it becomes part of my EV Charging Network.
  @US1.1
  Scenario: Owner creates a new Charging Station
    When the Owner creates the Charging Station "Wels Highway" at the location "Wels, Autobahnstrasse 7"
    Then the EV Charging Network has 11 Charging Stations
    And the Charging Station "Wels Highway" has the location "Wels, Autobahnstrasse 7"

  @US1.1
  Scenario: Owner cannot create a Charging Station with a name that already exists
    When the Owner tries to create the Charging Station "Vienna Central" at the location "Vienna, Praterstern 1"
    Then the action is rejected with the message "A Charging Station with the name 'Vienna Central' already exists."
    And the EV Charging Network has 10 Charging Stations
    And the Charging Station "Vienna Central" has the location "Vienna, Karlsplatz 1"

  # US1.2: As the Owner, I want to see a list of all my Charging Stations,
  #        so that I know which locations I operate.
  @US1.2
  Scenario: Owner sees all Charging Stations with name and location
    When the Owner lists all Charging Stations
    Then the list contains 10 Charging Stations
    And the list shows the following Charging Stations:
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

  @US1.2
  Scenario: A newly created Charging Station appears in the list
    Given the Owner creates the Charging Station "Wels Highway" at the location "Wels, Autobahnstrasse 7"
    When the Owner lists all Charging Stations
    Then the list contains 11 Charging Stations
    And the list contains the Charging Station "Wels Highway"
