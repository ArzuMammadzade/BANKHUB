package bankhub;

import java.util.UUID;

public class Account implements Identifiable {
    private final UUID id;
    private final String ownerName;
    private final AccountType type;
    private double balance;

    public Account(String ownerName, AccountType type, double balance) {
        this.id = UUID.randomUUID();
        this.ownerName = ownerName;
        this.type = type;
        this.balance = balance;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public AccountType getType() {
        return type;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    @Override
    public String toString() {
        return "%s (%s) — Balance: %.2f$".formatted(ownerName, type, balance);
    }
}
