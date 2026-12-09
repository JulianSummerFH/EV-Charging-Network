package evchargingnetwork;

public class CustomerAccount {

    private final String accountId;
    private double balance;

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
}