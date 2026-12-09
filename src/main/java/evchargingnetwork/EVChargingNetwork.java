package evchargingnetwork;

public class EVChargingNetwork {

    public static void main(String[] args) {

        ChargingStationManager stationManager =
                new ChargingStationManager();

        // US-O02: Create charging stations
        stationManager.addChargingStation(new ChargingStation("S01", "Vienna Central"));
        stationManager.addChargingStation(new ChargingStation("S02", "Vienna West"));
        stationManager.addChargingStation(new ChargingStation("S03", "Graz Central"));
        stationManager.addChargingStation(new ChargingStation("S04", "Linz Central"));
        stationManager.addChargingStation(new ChargingStation("S05", "Salzburg Central"));
        stationManager.addChargingStation(new ChargingStation("S06", "Innsbruck Central"));
        stationManager.addChargingStation(new ChargingStation("S07", "Klagenfurt Central"));
        stationManager.addChargingStation(new ChargingStation("S08", "St. Poelten"));
        stationManager.addChargingStation(new ChargingStation("S09", "Eisenstadt"));
        stationManager.addChargingStation(new ChargingStation("S10", "Bregenz"));

        // US-O01: View all charging stations
        System.out.println("=== US-O01: View all charging stations ===");

        for (ChargingStation station : stationManager.getAllChargingStations()) {
            System.out.println(station.getId() + " - " + station.getName());
        }

        System.out.println("Total charging stations: "
                + stationManager.getAllChargingStations().size());

        // US-O02: Reject duplicate station ID
        System.out.println("\n=== US-O02: Create charging station ===");

        try {
            stationManager.addChargingStation(
                    new ChargingStation("S01", "Duplicate Station"));
        } catch (IllegalArgumentException e) {
            System.out.println("Creation rejected: " + e.getMessage());
        }

        System.out.println("Total charging stations: "
                + stationManager.getAllChargingStations().size());

        // US-O03: Update charging station
        System.out.println("\n=== US-O03: Update charging station ===");

        stationManager.updateChargingStation("S01", "Vienna North");

        for (ChargingStation station : stationManager.getAllChargingStations()) {
            if (station.getId().equals("S01")) {
                System.out.println("Updated station: "
                        + station.getId() + " - " + station.getName());
            }
        }

        try {
            stationManager.updateChargingStation("S99", "Unknown Station");
        } catch (IllegalArgumentException e) {
            System.out.println("Update rejected: " + e.getMessage());
        }

        System.out.println("Total charging stations: "
                + stationManager.getAllChargingStations().size());

        // US-O06: Add chargers
        System.out.println("\n=== US-O06: Add chargers ===");

        ChargerManager chargerManager =
                new ChargerManager(stationManager);

        int chargerNumber = 1;

        for (ChargingStation station : stationManager.getAllChargingStations()) {

            chargerManager.addCharger(new Charger(
                    String.format("C%02d", chargerNumber++),
                    station.getId(),
                    ChargerType.AC
            ));

            chargerManager.addCharger(new Charger(
                    String.format("C%02d", chargerNumber++),
                    station.getId(),
                    ChargerType.DC
            ));
        }

        // US-O05: View chargers per station
        System.out.println("\n=== US-O05: View chargers per station ===");

        int totalChargers = 0;

        for (ChargingStation station : stationManager.getAllChargingStations()) {

            System.out.println("\n" + station.getId()
                    + " - " + station.getName());

            for (Charger charger :
                    chargerManager.getChargersByStation(station.getId())) {

                System.out.println(charger.getId()
                        + " - " + charger.getType()
                        + " - " + charger.getStatus());

                totalChargers++;
            }
        }

        System.out.println("\nTotal chargers: " + totalChargers);
        // US-O07: Update charger status
        System.out.println("\n=== US-O07: Update charger status ===");

        chargerManager.updateChargerStatus(
                "C01", ChargerStatus.OCCUPIED
        );

        chargerManager.updateChargerStatus(
                "C02", ChargerStatus.OUT_OF_ORDER
        );

        System.out.println("C01 - "
                + chargerManager.getChargerById("C01").getStatus());

        System.out.println("C02 - "
                + chargerManager.getChargerById("C02").getStatus());

        chargerManager.updateChargerStatus(
                "C01", ChargerStatus.AVAILABLE
        );

        System.out.println("C01 - "
                + chargerManager.getChargerById("C01").getStatus());
        // US-C01: Register customer accounts
        System.out.println("\n=== US-C01: Register customer accounts ===");

        CustomerManager customerManager = new CustomerManager();

        customerManager.registerCustomer(
                new Customer("CU01", "Anna Berger",
                        "anna@example.com", "Test1234")
        );

        customerManager.registerCustomer(
                new Customer("CU02", "Lukas Weber",
                        "lukas@example.com", "Test1234")
        );

        customerManager.registerCustomer(
                new Customer("CU03", "Maria Fischer",
                        "maria@example.com", "Test1234")
        );

        customerManager.registerCustomer(
                new Customer("CU04", "David Wagner",
                        "david@example.com", "Test1234")
        );

        customerManager.registerCustomer(
                new Customer("CU05", "Laura Bauer",
                        "laura@example.com", "Test1234")
        );

        for (Customer customer : customerManager.getAllCustomers()) {
            System.out.println(
                    customer.getId() + " - "
                            + customer.getName() + " - "
                            + customer.getEmail()
            );
        }

        try {
            customerManager.registerCustomer(
                    new Customer("CU06", "Duplicate Customer",
                            "anna@example.com", "Test1234")
            );
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Registration rejected: " + e.getMessage()
            );
        }

        System.out.println("Total customers: "
                + customerManager.getAllCustomers().size());
        // US-C02: Customer login
        System.out.println("\n=== US-C02: Customer login ===");

        try {
            Customer loggedInCustomer = customerManager.login(
                    "anna@example.com", "Test1234"
            );

            System.out.println("Login successful: "
                    + loggedInCustomer.getId() + " - "
                    + loggedInCustomer.getName());

        } catch (IllegalArgumentException e) {
            System.out.println("Login rejected: " + e.getMessage());
        }

        try {
            customerManager.login(
                    "anna@example.com", "WrongPassword"
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Login rejected: " + e.getMessage());
        }
        // US-C05: View account balance
        System.out.println("\n=== US-C05: View account balance ===");

        for (Customer customer : customerManager.getAllCustomers()) {

            double balance = customerManager.getAccountBalance(
                    customer.getId()
            );

            System.out.printf(
                    "%s - %s - Balance: %.2f EUR%n",
                    customer.getId(),
                    customer.getName(),
                    balance
            );
        }

        try {
            customerManager.getAccountBalance("CU99");

        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Balance request rejected: " + e.getMessage()
            );
        }
        // US-C06: Preload customer account
        System.out.println("\n=== US-C06: Preload customer account ===");

        customerManager.preloadAccount("CU01", 50.0);
        customerManager.preloadAccount("CU01", 25.0);

        try {
            customerManager.preloadAccount("CU01", -20.0);

        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Preload rejected: " + e.getMessage()
            );
        }

        CustomerAccount account =
                customerManager.getCustomerById("CU01").getAccount();

        for (PrepaidLoadItem item : account.getPrepaidLoadItems()) {

            System.out.printf(
                    "Preload: %.2f EUR - Balance after: %.2f EUR%n",
                    item.getAmount(),
                    item.getBalanceAfter()
            );
        }

        System.out.printf(
                "Current balance: %.2f EUR%n",
                account.getBalance()
        );

        System.out.println(
                "Total prepaid load items: "
                        + account.getPrepaidLoadItems().size()
        );
    }

}