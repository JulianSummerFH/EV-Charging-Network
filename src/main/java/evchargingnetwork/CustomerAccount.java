package evchargingnetwork;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.util.UUID;

public class CustomerAccount {

    private final String accountId;
    private double balance;

    private final List<PrepaidLoadItem> prepaidLoadItems =
            new ArrayList<>();

    public CustomerAccount(String accountId) {
        this.accountId = accountId;
        this.balance = 0.0;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public List<PrepaidLoadItem> getPrepaidLoadItems() {
        return new ArrayList<>(prepaidLoadItems);
    }

    public void preload(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Preload amount must be positive and finite"
            );
        }

        double newBalance = balance + amount;

        if (!Double.isFinite(newBalance)) {
            throw new IllegalArgumentException(
                    "Account balance exceeds allowed range"
            );
        }

        PrepaidLoadItem loadItem = new PrepaidLoadItem(
                UUID.randomUUID().toString(),
                LocalDateTime.now(),
                amount,
                newBalance
        );

        prepaidLoadItems.add(loadItem);
        balance = newBalance;
    }
}