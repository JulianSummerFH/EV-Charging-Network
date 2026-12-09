package evchargingnetwork;

import java.time.LocalDateTime;

public class PrepaidLoadItem {

    private final String loadId;
    private final LocalDateTime date;
    private final double amount;
    private final double balanceAfter;

    public PrepaidLoadItem(
            String loadId,
            LocalDateTime date,
            double amount,
            double balanceAfter) {

        this.loadId = loadId;
        this.date = date;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public String getLoadId() {
        return loadId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }
}