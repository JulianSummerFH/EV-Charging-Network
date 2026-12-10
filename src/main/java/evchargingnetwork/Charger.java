package evchargingnetwork;

public class Charger {

    private final String id;
    private final String stationId;
    private final ChargerType type;
    private ChargerStatus status;

    public Charger(String id, String stationId, ChargerType type) {
        this.id = id;
        this.stationId = stationId;
        this.type = type;
        this.status = ChargerStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public String getStationId() {
        return stationId;
    }

    public ChargerType getType() {
        return type;
    }

    public ChargerStatus getStatus() {
        return status;
    }

    public void setStatus(ChargerStatus status) {
        this.status = status;
    }
}
