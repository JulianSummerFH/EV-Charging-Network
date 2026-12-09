package evchargingnetwork;

import java.util.ArrayList;
import java.util.List;

public class ChargerManager {

    private final List<Charger> chargers = new ArrayList<>();
    private final ChargingStationManager stationManager;

    public ChargerManager(ChargingStationManager stationManager) {
        this.stationManager = stationManager;
    }

    public void addCharger(Charger charger) {

        boolean stationExists = stationManager
                .getAllChargingStations()
                .stream()
                .anyMatch(station -> station.getId()
                        .equals(charger.getStationId()));

        if (!stationExists) {
            throw new IllegalArgumentException(
                    "Charging station not found: "
                            + charger.getStationId()
            );
        }

        for (Charger existingCharger : chargers) {
            if (existingCharger.getId().equals(charger.getId())) {
                throw new IllegalArgumentException(
                        "Charger ID already exists"
                );
            }
        }

        chargers.add(charger);
    }

    public List<Charger> getChargersByStation(String stationId) {

        List<Charger> result = new ArrayList<>();

        for (Charger charger : chargers) {
            if (charger.getStationId().equals(stationId)) {
                result.add(charger);
            }
        }

        return result;
    }
    public Charger getChargerById(String id) {

        for (Charger charger : chargers) {
            if (charger.getId().equals(id)) {
                return charger;
            }
        }

        throw new IllegalArgumentException(
                "Charger not found: " + id
        );
    }

    public void updateChargerStatus(String id, ChargerStatus status) {
        getChargerById(id).setStatus(status);
    }

}