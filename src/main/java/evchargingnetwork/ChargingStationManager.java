package evchargingnetwork;

import java.util.ArrayList;
import java.util.List;

public class ChargingStationManager {

    private final List<ChargingStation> chargingStations = new ArrayList<>();

    public void addChargingStation(ChargingStation station) {

        for (ChargingStation existingStation : chargingStations) {
            if (existingStation.getId().equals(station.getId())) {
                throw new IllegalArgumentException(
                        "Charging station ID already exists"
                );
            }
        }

        chargingStations.add(station);
    }

    public List<ChargingStation> getAllChargingStations() {
        return new ArrayList<>(chargingStations);
    }

    public void updateChargingStation(String id, String name) {

        for (ChargingStation station : chargingStations) {
            if (station.getId().equals(id)) {
                station.setName(name);
                return;
            }
        }

        throw new IllegalArgumentException(
                "Charging station not found: " + id
        );
    }
}