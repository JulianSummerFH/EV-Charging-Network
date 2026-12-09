package evchargingnetwork;

import java.util.ArrayList;
import java.util.List;

public class ChargingNetwork {

    private final List<ChargingStation> chargingStations = new ArrayList<>();

    public void addChargingStation(ChargingStation station) {
        chargingStations.add(station);
    }

    public List<ChargingStation> getAllChargingStations() {
        return new ArrayList<>(chargingStations);
    }
}
