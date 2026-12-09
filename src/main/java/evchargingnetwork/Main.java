package evchargingnetwork;

public class Main {

    public static void main(String[] args) {

        ChargingNetwork network = new ChargingNetwork();

        network.addChargingStation(new ChargingStation("S01", "Vienna Central"));
        network.addChargingStation(new ChargingStation("S02", "Vienna West"));
        network.addChargingStation(new ChargingStation("S03", "Graz Central"));
        network.addChargingStation(new ChargingStation("S04", "Linz Central"));
        network.addChargingStation(new ChargingStation("S05", "Salzburg Central"));
        network.addChargingStation(new ChargingStation("S06", "Innsbruck Central"));
        network.addChargingStation(new ChargingStation("S07", "Klagenfurt Central"));
        network.addChargingStation(new ChargingStation("S08", "St. Poelten"));
        network.addChargingStation(new ChargingStation("S09", "Eisenstadt"));
        network.addChargingStation(new ChargingStation("S10", "Bregenz"));

        System.out.println("EV Charging Network");
        System.out.println("-------------------");
        System.out.println("All charging stations:");

        for (ChargingStation station : network.getAllChargingStations()) {
            System.out.println(station.getId() + " - " + station.getName());
        }

        System.out.println();
        System.out.println("Total charging stations: "
                + network.getAllChargingStations().size());
    }
}